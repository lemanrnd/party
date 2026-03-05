
ALTER TABLE market_segment_ref DROP is_root;
ALTER TABLE market_segment_ref DROP description;
ALTER TABLE market_segment_ref DROP name;
ALTER TABLE market_segment_ref DROP parent_id;

ALTER TABLE market_segment_ref ADD COLUMN referred_type character varying(255) DEFAULT 'ReferredType';

UPDATE market_segment_ref SET referred_type='ReferredType' WHERE referred_type IS NULL;

UPDATE market_segment_ref SET type='MarketSegment' WHERE type='MarketSegmentRef';
UPDATE market_segment_ref SET base_type='MarketSegment' WHERE base_type='MarketSegmentRef';