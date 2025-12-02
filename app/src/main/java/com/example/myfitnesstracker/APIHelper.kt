package com.example.myfitnesstracker

import android.content.Context
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class APIHelper(private val context: Context) {
    private val requestQueue: RequestQueue = Volley.newRequestQueue(context)

    companion object {
        // IMPORTANT: Replace with your computer's IP address
        private const val BASE_URL = "http://10.0.2.2/auth_api/"
        private const val REGISTER_URL = "${BASE_URL}register.php"
        private const val LOGIN_URL = "${BASE_URL}login.php"
        private const val SET_GOAL_URL = "${BASE_URL}setgoal.php"
        private const val VIEW_GOALS_URL = "${BASE_URL}viewgoals.php"
    }

    fun register(
        username: String,
        email: String,
        password: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val request = object : StringRequest(
            Request.Method.POST,
            REGISTER_URL,
            { response ->
                try {
                    val jsonResponse = JSONObject(response)
                    if (jsonResponse.getBoolean("success")) {
                        onSuccess(jsonResponse.getString("message"))
                    } else {
                        onError(jsonResponse.getString("message"))
                    }
                } catch (e: Exception) {
                    onError("Error parsing response")
                }
            },
            { error ->
                onError(error.message ?: "Network error")
            }
        ) {
            override fun getParams(): Map<String, String> {
                return hashMapOf(
                    "username" to username,
                    "email" to email,
                    "password" to password
                )
            }
        }
        requestQueue.add(request)
    }

    fun login(
        email: String,
        password: String,
        onSuccess: (String, Int) -> Unit,
        onError: (String) -> Unit
    ) {
        val request = object : StringRequest(
            Request.Method.POST,
            LOGIN_URL,
            { response ->
                try {
                    val jsonResponse = JSONObject(response)
                    if (jsonResponse.getBoolean("success")) {
                        val username = jsonResponse.getString("username")
                        val userId = jsonResponse.getInt("user_id")
                        onSuccess(username, userId)
                    } else {
                        onError(jsonResponse.getString("message"))
                    }
                } catch (e: Exception) {
                    onError("Error parsing response: ${e.message}")
                }
            },
            { error ->
                onError(error.message ?: "Network error")
            }
        ) {
            override fun getParams(): Map<String, String> {
                return hashMapOf(
                    "email" to email,
                    "password" to password
                )
            }
        }
        requestQueue.add(request)
    }

    fun setGoal(
        userId: Int,
        walking: Int,
        running: Int,
        swimming: Int,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val request = object : StringRequest(
            Request.Method.POST,
            SET_GOAL_URL,
            { response ->
                try {
                    val jsonResponse = JSONObject(response)
                    if (jsonResponse.getBoolean("success")) {
                        onSuccess(jsonResponse.getString("message"))
                    } else {
                        onError(jsonResponse.getString("message"))
                    }
                } catch (e: Exception) {
                    onError("Error parsing response: ${e.message}")
                }
            },
            { error ->
                onError(error.message ?: "Network error")
            }
        ) {
            override fun getParams(): Map<String, String> {
                return hashMapOf(
                    "user_id" to userId.toString(),
                    "walking" to walking.toString(),
                    "running" to running.toString(),
                    "swimming" to swimming.toString()
                )
            }
        }
        requestQueue.add(request)
    }

    // New function for viewing goals
    fun viewGoals(
        userId: Int,
        onSuccess: (List<Goal>) -> Unit,
        onError: (String) -> Unit
    ) {
        val request = object : StringRequest(
            Request.Method.POST,
            VIEW_GOALS_URL,
            { response ->
                try {
                    val jsonResponse = JSONObject(response)
                    if (jsonResponse.getBoolean("success")) {
                        val goalsArray = jsonResponse.getJSONArray("goals")
                        val goalsList = mutableListOf<Goal>()

                        for (i in 0 until goalsArray.length()) {
                            val goalJson = goalsArray.getJSONObject(i)
                            val goal = Goal(
                                id = goalJson.getInt("id"),
                                walking = goalJson.getInt("walking"),
                                running = goalJson.getInt("running"),
                                swimming = goalJson.getInt("swimming"),
                                month = goalJson.getString("month"),
                                monthName = goalJson.getString("month_name")
                            )
                            goalsList.add(goal)
                        }
                        onSuccess(goalsList)
                    } else {
                        onError(jsonResponse.getString("message"))
                    }
                } catch (e: Exception) {
                    onError("Error parsing response: ${e.message}")
                }
            },
            { error ->
                onError(error.message ?: "Network error")
            }
        ) {
            override fun getParams(): Map<String, String> {
                return hashMapOf("user_id" to userId.toString())
            }
        }
        requestQueue.add(request)
    }
}

// Data class for Goal
data class Goal(
    val id: Int,
    val walking: Int,
    val running: Int,
    val swimming: Int,
    val month: String,
    val monthName: String
)