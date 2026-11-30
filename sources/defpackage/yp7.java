package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class yp7 {
    public final CharSequence a;
    public final long b;
    public final z88 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public yp7(CharSequence charSequence, long j, z88 z88Var) {
        this.a = charSequence;
        this.b = j;
        this.c = z88Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            yp7 yp7Var = (yp7) arrayList.get(i);
            z88 z88Var = yp7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = yp7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", yp7Var.b);
            bundle.putCharSequence("sender", z88Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", xp7.a(fo.G(z88Var)));
            } else {
                bundle.putBundle("person", z88Var.b());
            }
            String str = yp7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = yp7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", yp7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        z88 z88Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = xp7.b(charSequence, j, fo.G(z88Var));
        } else {
            a = wp7.a(charSequence, j, z88Var.a);
        }
        String str = this.e;
        if (str != null) {
            wp7.b(a, str, this.f);
        }
        return a;
    }
}
