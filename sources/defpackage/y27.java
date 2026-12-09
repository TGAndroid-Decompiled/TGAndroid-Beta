package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.RemoteCallbackList;
import java.util.ArrayList;
public class y27 {
    public final MediaSession a;
    public final x27 b;
    public final h37 c;
    public final Bundle e;
    public tn8 g;
    public ArrayList h;
    public iz6 i;
    public byte j;
    public int k;
    public v27 l;
    public j47 m;
    public final Object d = new Object();
    public final RemoteCallbackList f = new RemoteCallbackList();

    public y27(Context context, String str, Bundle bundle) {
        MediaSession a = a(context, str, bundle);
        this.a = a;
        x27 x27Var = new x27(this);
        this.b = x27Var;
        this.c = new h37(a.getSessionToken(), x27Var);
        this.e = bundle;
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
    }

    public final v27 b() {
        v27 v27Var;
        synchronized (this.d) {
            v27Var = this.l;
        }
        return v27Var;
    }

    public j47 c() {
        j47 j47Var;
        synchronized (this.d) {
            j47Var = this.m;
        }
        return j47Var;
    }

    public void d(j47 j47Var) {
        synchronized (this.d) {
            this.m = j47Var;
        }
    }
}
