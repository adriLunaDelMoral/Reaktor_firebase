package es.iesjandula.reaktor.firebase.config;

import java.io.FileInputStream;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;

import jakarta.annotation.PostConstruct;

@Configuration
public class FirebaseConfig
{
    @Value("${reaktor.googleCredentialsFile}")
    private String googleCredentialsFile;

    @PostConstruct
    public void initializeFirebase() throws IOException
    {
        if (!FirebaseApp.getApps().isEmpty())
        {
            return;
        }

        try (FileInputStream serviceAccount = new FileInputStream(this.googleCredentialsFile))
        {
            GoogleCredentials credentials = GoogleCredentials.fromStream(serviceAccount);
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(credentials)
                    .build();
            FirebaseApp.initializeApp(options);
        }
    }
}
