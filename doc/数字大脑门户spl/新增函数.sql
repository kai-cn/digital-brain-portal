CREATE DEFINER=`root`@`localhost` FUNCTION `CURRVAL`(v_seq_name VARCHAR(50)) RETURNS int(11)
begin 
declare value integer; 
set value = 0; 
select current_val into value from sequence where seq_name = v_seq_name;  
return value;
end


CREATE DEFINER=`root`@`localhost` FUNCTION `NEXTVAL`(v_seq_name VARCHAR(50)) RETURNS int(11)
begin  
update sequence set current_val = current_val + increment_val where seq_name = v_seq_name;
return currval(v_seq_name);
end