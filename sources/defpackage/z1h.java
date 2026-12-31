package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
public abstract class z1h {
    public static void a() {
        a.b.getSharedPreferences("saved_tokens_login", 0).edit().clear().apply();
        a.b.getSharedPreferences("saved_tokens", 0).edit().clear().apply();
    }

    public static ArrayList b() {
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("saved_tokens_login", 0);
        int i = sharedPreferences.getInt("count", 0);
        if (i == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < i; i2++) {
            try {
                SerializedData serializedData = new SerializedData(Utilities.w(sharedPreferences.getString("log_in_token_" + i2, "")));
                egd a = egd.a(serializedData, serializedData.readInt32(true), true);
                if (a instanceof fgd) {
                    arrayList.add((fgd) a);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
        return arrayList;
    }
}
