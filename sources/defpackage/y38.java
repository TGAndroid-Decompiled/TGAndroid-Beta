package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class y38 {
    public final CharSequence a;
    public final long b;
    public final sn8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public y38(CharSequence charSequence, long j, sn8 sn8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = sn8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            y38 y38Var = (y38) arrayList.get(i);
            sn8 sn8Var = y38Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = y38Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", y38Var.b);
            bundle.putCharSequence("sender", sn8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", x38.a(fq.G(sn8Var)));
            } else {
                bundle.putBundle("person", sn8Var.b());
            }
            String str = y38Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = y38Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", y38Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        sn8 sn8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = x38.b(charSequence, j, fq.G(sn8Var));
        } else {
            a = w38.a(charSequence, j, sn8Var.a);
        }
        String str = this.e;
        if (str != null) {
            w38.b(a, str, this.f);
        }
        return a;
    }
}
