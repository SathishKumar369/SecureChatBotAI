
package model;

import java.time.LocalDateTime;

public class Message{
    
    private String sender;
    private String encryptedText;
    private LocalDateTime timestamp;
    
    public Message(String sender, String encryptedText){
        this.sender = sender;
        this.encryptedText = encryptedText;
        this.timestamp = LocalDateTime.now();
    }
    
    public String getSender(){
        return sender;
    }
    
    public String getEncryptedText(){
        return encryptedText;
    }
    
    public LocalDateTime getTimestamp(){
        return timestamp;
    }
    
}