package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class ys7 {
    public final CharSequence a;
    public final long b;
    public final bc8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public ys7(CharSequence charSequence, long j, bc8 bc8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = bc8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ys7 ys7Var = (ys7) arrayList.get(i);
            bc8 bc8Var = ys7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = ys7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", ys7Var.b);
            bundle.putCharSequence("sender", bc8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", xs7.a(so.G(bc8Var)));
            } else {
                bundle.putBundle("person", bc8Var.b());
            }
            String str = ys7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = ys7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", ys7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        bc8 bc8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = xs7.b(charSequence, j, so.G(bc8Var));
        } else {
            a = ws7.a(charSequence, j, bc8Var.a);
        }
        String str = this.e;
        if (str != null) {
            ws7.b(a, str, this.f);
        }
        return a;
    }
}
