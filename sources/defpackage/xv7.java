package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class xv7 {
    public final CharSequence a;
    public final long b;
    public final ve8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public xv7(CharSequence charSequence, long j, ve8 ve8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = ve8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xv7 xv7Var = (xv7) arrayList.get(i);
            ve8 ve8Var = xv7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = xv7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", xv7Var.b);
            bundle.putCharSequence("sender", ve8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", wv7.a(fp.G(ve8Var)));
            } else {
                bundle.putBundle("person", ve8Var.b());
            }
            String str = xv7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = xv7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", xv7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        ve8 ve8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = wv7.b(charSequence, j, fp.G(ve8Var));
        } else {
            a = vv7.a(charSequence, j, ve8Var.a);
        }
        String str = this.e;
        if (str != null) {
            vv7.b(a, str, this.f);
        }
        return a;
    }
}
