package defpackage;

import android.support.v4.media.session.MediaSessionCompat$Token;
public final class x11 {
    public final boolean a;
    public final int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public final Object g;

    public x11(u3c u3cVar, int i, x11 x11Var, bl3 bl3Var, boolean z) {
        this.c = true;
        this.d = false;
        this.e = u3cVar;
        this.b = i;
        this.a = z;
        this.f = x11Var;
        this.g = bl3Var;
    }

    public x11(boolean z, int i, String str, String str2, MediaSessionCompat$Token mediaSessionCompat$Token, boolean z2, boolean z3) {
        this.a = z;
        this.b = i;
        this.f = str;
        this.g = str2;
        this.e = mediaSessionCompat$Token;
        this.c = z2;
        this.d = z3;
    }
}
