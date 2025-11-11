package ex04;

import java.util.LinkedList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class MessageStore {
    
    private List<String> users;
    private List<Message> messages;
    
    public MessageStore() {
        users = new LinkedList<>();
        messages = new LinkedList<>();
    }
    
    public synchronized void register(String user) {
        if(users.contains(user)) {
            throw new RuntimeException("User is already registered");
        }
        
        users.add(user);
    }
    
    public synchronized void store(Message message) {
        if(!users.contains(message.sender()) || !users.contains(message.receiver())) {
            throw new RuntimeException("Sender or receiver is not registered");
        }
        
        messages.add(message);
    }
    
    public synchronized List<Message> get(String receiver) {
        if(!users.contains(receiver)) {
            throw new RuntimeException("Receiver is not registered");
        }
        
        Predicate<Message> messageBelongsToReceiver = m -> m.receiver().equals(receiver);
        
        List<Message> result = messages.stream().filter(messageBelongsToReceiver)
            .collect(Collectors.toList());
            
        messages.removeIf(messageBelongsToReceiver);
        
        return result;
    }
    
}