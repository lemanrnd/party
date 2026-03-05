package com.pia.orbitant.partymanagement.util;

import com.pia.orbitant.common.core.util.CommonConstants;
import com.pia.orbitant.common.core.util.PaginationUtil;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponents;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public interface ResponseUtil {

    static HttpStatus getHttpStatus(Page<?> pager, Integer limit) {

        if (limit == null) {
            return HttpStatus.OK;
        }

        if (!pager.getContent().isEmpty()) {
            if (pager.getTotalElements() <= limit) {
                return HttpStatus.OK;
            } else {
                return HttpStatus.PARTIAL_CONTENT;
            }
        } else {
            return HttpStatus.OK;
        }

    }

    static HttpHeaders preparePageHeaders(HttpServletResponse response, HttpServletRequest request, Page<?> pager, Integer offset) {

        HttpHeaders headers = new HttpHeaders();
        headers.add(PartyConstants.REST_HEADER_X_TOTAL_COUNT, String.valueOf(pager.getTotalElements()));

        if (offset != null) {
            int count = pager.getSize() * (pager.getNumber() + 1);
            long total = pager.getTotalElements();

            String responseContentRange = "items " +
                    count +
                    "-" +
                    (count < total ? count : total) +
                    " / " +
                    total;
            response.setHeader(PartyConstants.REST_HEADER_CONTENT_RANGE, responseContentRange);

            UriComponents uriComponents = ServletUriComponentsBuilder.fromRequest(request).build();
            StringBuilder linkHeader = new StringBuilder();

            int limit = pager.getSize();

            if (!pager.isEmpty()) {
                final String uriForSelfPage = PaginationUtil.constructPageUri(uriComponents, offset,
                        limit);
                linkHeader.append(PaginationUtil.createLinkHeader(uriForSelfPage, CommonConstants.SELF));
            }
            if (pager.hasNext()) {
                final String uriForNextPage = PaginationUtil.constructPageUri(uriComponents, offset + limit,
                        limit);
                PaginationUtil.appendCommaIfNecessary(linkHeader);
                linkHeader.append(PaginationUtil.createLinkHeader(uriForNextPage, CommonConstants.NEXT));
            }
            if (pager.hasPrevious()) {
                final String uriForPrevPage = PaginationUtil.constructPageUri(uriComponents, offset - limit,
                        limit);
                PaginationUtil.appendCommaIfNecessary(linkHeader);
                linkHeader.append(PaginationUtil.createLinkHeader(uriForPrevPage, CommonConstants.PREVIOUS));
            }
            if (!pager.isFirst()) {
                final String uriForFirstPage = PaginationUtil.constructPageUri(uriComponents, 0, limit);
                PaginationUtil.appendCommaIfNecessary(linkHeader);
                linkHeader.append(PaginationUtil.createLinkHeader(uriForFirstPage, CommonConstants.FIRST));
            }
            if (!pager.isLast()) {
                final String uriForLastPage = PaginationUtil.constructPageUri(uriComponents, (pager.getTotalPages() - 1) * limit,
                        limit);
                PaginationUtil.appendCommaIfNecessary(linkHeader);
                linkHeader.append(PaginationUtil.createLinkHeader(uriForLastPage, CommonConstants.LAST));
            }

            headers.add(PartyConstants.REST_HEADER_LINK, linkHeader.toString());
        }

        return headers;

    }

}
