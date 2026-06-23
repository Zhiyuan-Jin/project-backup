package eist24l03p03.activitymicroservice.Controller;

import eist24l03p03.activitymicroservice.FollowRequest;
import eist24l03p03.activitymicroservice.Tweet;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import eist24l03p03.activitymicroservice.User;

@RestController
@RequestMapping("/activity")
public class ActivityController {
    // TODO: implement the methods of this class. Make a use of the provided data structures
    private Map<Integer, List<Tweet>> userActivityMap = new HashMap<>();
    private Map<Integer, List<User>> userFollowedMap = new HashMap<>();

    @GetMapping("/getActivity/{id}")
    public List<Tweet> getActivity(@PathVariable("id") int userID) {
        if (userActivityMap.get(userID) == null) {
            return new ArrayList<>();
        } else {
            return userActivityMap.get(userID);
        }
    }

    //1. The method should have the /addActivity endpoint.
    @PostMapping("/addActivity")
    public void addActivity(@RequestBody Tweet tweet) {
        //2. It adds a new Tweet as an activity for the User by extracting the user id from the tweet,
        int userID = tweet.getUser().getUserID();

        // 3.  creating a list for the user if it doesn't exist,
        userActivityMap.putIfAbsent(userID, new ArrayList<>());
        List<Tweet> tweetList = userActivityMap.get(userID);

        // 4. and adding the tweet to the user's list of activities (called userActivityMap).
        tweetList.add(tweet);
        userActivityMap.put(userID, tweetList);
    }

    @PostMapping("/addFollower")
    public void addFollower(@RequestBody FollowRequest followRequest) {
        int userID = followRequest.getFollower().getUserID();
        userFollowedMap.putIfAbsent(userID, new ArrayList<>());
        List<User> followList = userFollowedMap.get(userID);
        followList.add(followRequest.getFollowed());
        userFollowedMap.put(userID, followList);
    }

    @DeleteMapping("/deleteActivity")
    public void deleteActivity(@RequestBody Tweet tweet) {
        List<Tweet> tweetList=userActivityMap.get(tweet.getUser().getUserID());
        if(tweetList!=null)tweetList.remove(tweet);else {return;}
        userActivityMap.put(tweet.getUser().getUserID(), tweetList);
    }
    @DeleteMapping("/deleteFollower")
    public void deleteFollower(@RequestBody FollowRequest followRequest) {
        int userID = followRequest.getFollower().getUserID();
        List<User> followList = userFollowedMap.get(userID);
        followList.remove(followRequest.getFollowed());
        userFollowedMap.put(userID, followList);
    }
    @GetMapping("/getFollowedList/{id}")
    public List<User> getFollowedList(@PathVariable("id") int userID) {
        // TODO: this method is also not complete, so you have to implement it accordingly :)
        if (userFollowedMap.get(userID) == null) {
            return new ArrayList<>();
        } else {
            return userFollowedMap.get(userID);
        }

    }


}