## Container Overflow Fix
A mod for Minecraft preventing a potential log spam caused by desync between client and server.  
When client receives slot update packets from server for slotID larger than container size (because of desync), it may spam IndexOutOfBoundsException in the log and cause huge lag on the client. This removes the spam by checking slot ID before setting it.  