# Behavioral Design Patterns

> Behavioral design patterns focus on how objects interact and communicate with each other, helping to define the flow of control in a system. These patterns simplify complex communication logic between objects while promoting loose coupling.

---

# Observer Pattern

## Definition
> The Observer Pattern is a behavioral design pattern that defines a one-to-many dependency between objects so when one object (the subject) changes its state, all its dependents (the observers) are notified and updated automatically.

The Observer Pattern is a behavioral design pattern where an object, known as the **subject**, maintains a list of dependents (**observers**) and notifies them of any state changes, usually by calling one of their methods.

**Example:**
When we subscribe to a YouTube channel, we don't have to keep visiting the channel to check for new videos. As soon as a new video is uploaded, the user gets notified instantly.

---

## The Problem

```java
import java.util.*;

class YouTubeChannel {
    public void uploadNewVideo(String videoTitle) {
        // Upload the video
        System.out.println("Uploading: " + videoTitle + "\n");

        // Manually notify users
        System.out.println("Sending email to user1@example.com");
        System.out.println("Pushing in-app notification to user3@example.com");
    }
}

class Main {
    public static void main(String[] args) {
        // Create a channel and upload a new video
        YouTubeChannel channel = new YouTubeChannel();
        channel.uploadNewVideo("Design Patterns in Java");
    }
}
```

**Issues with this approach:**
- The `YouTubeChannel` class is directly responsible for how users are notified. If tomorrow we want to send an SMS or push notification, we’ll have to edit this class.
- The notification logic (email, app, etc.) is hardcoded. You can't reuse or extend this behavior in other places without copying code.
- **Violation of Single Responsibility Principle (SRP):** The class is doing two things: handling video uploads and managing user notifications. Ideally, each class should have one responsibility.

---

## Solution: Observer Pattern

```java
import java.util.*;

// Observer Interface
interface Subscriber {
    void update(String videoTitle);
}

// Concrete Observer: Email
class EmailSubscriber implements Subscriber {
    private String email;

    public EmailSubscriber(String email) {
        this.email = email;
    }

    @Override
    public void update(String videoTitle) {
        System.out.println("Email sent to " + email + ": New video uploaded - " + videoTitle);
    }
}

// Concrete Observer: Mobile App
class MobileAppSubscriber implements Subscriber {
    private String username;

    public MobileAppSubscriber(String username) {
        this.username = username;
    }

    @Override
    public void update(String videoTitle) {
        System.out.println("Notification sent to " + username + ": New video uploaded - " + videoTitle);
    }
}

// Subject Interface
interface Channel {
    void subscribe(Subscriber subscribe);
    void unsubscribe(Subscriber subscribe);
    void notifySubscribers(String videoTitle);
}

// Concrete Subject: YouTubeChannel
class YouTubeChannel implements Channel {
    private List<Subscriber> subscribes;
    private String channelName;

    public YouTubeChannel(String channelName) {
        subscribes = new ArrayList<>();
        this.channelName = channelName;
    }

    @Override
    public void subscribe(Subscriber subscribe) {
        subscribes.add(subscribe);
    }

    @Override
    public void unsubscribe(Subscriber subscribe) {
        subscribes.remove(subscribe);
    }

    @Override
    public void notifySubscribers(String videoTitle) {
        for (Subscriber subscribe : subscribes) {
            subscribe.update(videoTitle);
        }
    }

    public void uploadVideo(String videoTitle) {
        System.out.println(channelName + " uploaded: " + videoTitle + "\n");
        notifySubscribers(videoTitle);
    }
}

public class Main {
    public static void main(String[] args) {
        YouTubeChannel tuf = new YouTubeChannel("takeUforward");

        tuf.subscribe(new MobileAppSubscriber("raj"));
        tuf.subscribe(new EmailSubscriber("rahul@company.com"));

        tuf.uploadVideo("observer-pattern");
    }
}
```