package vivek.harman.gaadiipakdo;

import android.app.Application;
import android.content.pm.ApplicationInfo;

import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.FirebaseAppCheck;
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory;
import com.google.firebase.appcheck.playintegrity.PlayIntegrityAppCheckProviderFactory;

/**
 * Sets up Firebase App Check once, before any screen runs.
 * App Check stops other apps from calling your Gemini endpoint.
 */
public class GaadiiApp extends Application {

    @Override
    public void onCreate() {
        super.onCreate();

        FirebaseApp.initializeApp(this);

        boolean isDebuggable =
                (getApplicationInfo().flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0;

        FirebaseAppCheck appCheck = FirebaseAppCheck.getInstance();

        if (isDebuggable) {
            // Debug builds: prints a debug token in Logcat that you add in Firebase Console
            appCheck.installAppCheckProviderFactory(
                    DebugAppCheckProviderFactory.getInstance());
        } else {
            // Release builds installed from Google Play
            appCheck.installAppCheckProviderFactory(
                    PlayIntegrityAppCheckProviderFactory.getInstance());
        }
    }
}
