package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class xs7 {
    public final CharSequence a;
    public final long b;
    public final ac8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public xs7(CharSequence charSequence, long j, ac8 ac8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = ac8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xs7 xs7Var = (xs7) arrayList.get(i);
            ac8 ac8Var = xs7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = xs7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", xs7Var.b);
            bundle.putCharSequence("sender", ac8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", ws7.a(so.G(ac8Var)));
            } else {
                bundle.putBundle("person", ac8Var.b());
            }
            String str = xs7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = xs7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", xs7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        ac8 ac8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = ws7.b(charSequence, j, so.G(ac8Var));
        } else {
            a = vs7.a(charSequence, j, ac8Var.a);
        }
        String str = this.e;
        if (str != null) {
            vs7.b(a, str, this.f);
        }
        return a;
    }
}
