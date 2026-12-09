package defpackage;

import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.HashSet;
import java.util.Iterator;
public final class wh9 {
    public final String a;
    public final Bundle b;
    public final HashSet c;

    public wh9(String str, Bundle bundle, HashSet hashSet) {
        this.a = str;
        this.b = bundle;
        this.c = hashSet;
    }

    public static RemoteInput[] a(wh9[] wh9VarArr) {
        if (wh9VarArr == null) {
            return null;
        }
        RemoteInput[] remoteInputArr = new RemoteInput[wh9VarArr.length];
        for (int i = 0; i < wh9VarArr.length; i++) {
            wh9 wh9Var = wh9VarArr[i];
            wh9Var.getClass();
            RemoteInput.Builder addExtras = new RemoteInput.Builder("extra_voice_reply").setLabel(wh9Var.a).setChoices(null).setAllowFreeFormInput(true).addExtras(wh9Var.b);
            if (Build.VERSION.SDK_INT >= 26) {
                Iterator it = wh9Var.c.iterator();
                while (it.hasNext()) {
                    r10.j(addExtras, (String) it.next());
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                td.t(addExtras);
            }
            remoteInputArr[i] = addExtras.build();
        }
        return remoteInputArr;
    }
}
