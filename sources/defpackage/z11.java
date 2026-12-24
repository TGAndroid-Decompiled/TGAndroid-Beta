package defpackage;

import android.support.v4.media.session.MediaSessionCompat$Token;
public final class z11 {
    public final boolean a;
    public final int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public final Object g;

    public z11(a5c a5cVar, int i, z11 z11Var, dl3 dl3Var, boolean z) {
        this.c = true;
        this.d = false;
        this.e = a5cVar;
        this.b = i;
        this.a = z;
        this.f = z11Var;
        this.g = dl3Var;
    }

    public z11(boolean z, int i, String str, String str2, MediaSessionCompat$Token mediaSessionCompat$Token, boolean z2, boolean z3) {
        this.a = z;
        this.b = i;
        this.f = str;
        this.g = str2;
        this.e = mediaSessionCompat$Token;
        this.c = z2;
        this.d = z3;
    }
}
