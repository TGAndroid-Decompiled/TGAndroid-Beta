package defpackage;

import android.app.Notification;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
public final class yx7 {
    public final CharSequence a;
    public final long b;
    public final gh8 c;
    public final Bundle d = new Bundle();
    public String e;
    public Uri f;

    public yx7(CharSequence charSequence, long j, gh8 gh8Var) {
        this.a = charSequence;
        this.b = j;
        this.c = gh8Var;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            yx7 yx7Var = (yx7) arrayList.get(i);
            gh8 gh8Var = yx7Var.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = yx7Var.a;
            if (charSequence != null) {
                bundle.putCharSequence("text", charSequence);
            }
            bundle.putLong("time", yx7Var.b);
            bundle.putCharSequence("sender", gh8Var.a);
            if (Build.VERSION.SDK_INT >= 28) {
                bundle.putParcelable("sender_person", xx7.a(sp.G(gh8Var)));
            } else {
                bundle.putBundle("person", gh8Var.b());
            }
            String str = yx7Var.e;
            if (str != null) {
                bundle.putString("type", str);
            }
            Uri uri = yx7Var.f;
            if (uri != null) {
                bundle.putParcelable("uri", uri);
            }
            bundle.putBundle("extras", yx7Var.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }

    public final Notification.MessagingStyle.Message b() {
        Notification.MessagingStyle.Message a;
        int i = Build.VERSION.SDK_INT;
        long j = this.b;
        gh8 gh8Var = this.c;
        CharSequence charSequence = this.a;
        if (i >= 28) {
            a = xx7.b(charSequence, j, sp.G(gh8Var));
        } else {
            a = wx7.a(charSequence, j, gh8Var.a);
        }
        String str = this.e;
        if (str != null) {
            wx7.b(a, str, this.f);
        }
        return a;
    }
}
