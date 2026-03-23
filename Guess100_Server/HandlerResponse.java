package ch.kri.multiuser.mua_2026.exam2.Guess100_Server;

import org.json.JSONObject;

/**
 * Package-private, so we do not bother with getters and setters. Only handlers use this class,
 * and they must know what they are doing.
 */
public class HandlerResponse {
    int statusCode = 200; // Optimistic default
    JSONObject jsonOut = new JSONObject();
}
