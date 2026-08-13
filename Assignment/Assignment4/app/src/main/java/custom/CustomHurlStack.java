package custom;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.toolbox.HttpResponse;
import com.android.volley.toolbox.HurlStack;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CustomHurlStack extends HurlStack {
    @Override
    public HttpResponse executeRequest(Request<?> request, Map<String, String> additionalHeaders){

        Map<String, String> headers = new HashMap<>(additionalHeaders);
        headers.put("X-Android-Package", "com.example.assignment4");
        headers.put("X-Android-Cert", "C8EEAC633B3B014827D81CF7D7329D6CC21A9F28");

        try {
            return super.executeRequest(request, headers);
        } catch (IOException e) {

        } catch (AuthFailureError authFailureError) {
        }

        return null;
    }
}
