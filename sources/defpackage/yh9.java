package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class yh9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public yh9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(yh9[] yh9VarArr) {
        if (yh9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[yh9VarArr.length];
        for (int i = 0; i < yh9VarArr.length; i++) {
            yh9 yh9Var = yh9VarArr[i];
            yh9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(yh9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(yh9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = yh9Var.c.iterator();
                while (it.hasNext()) {
                    k20.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                pe.C(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
