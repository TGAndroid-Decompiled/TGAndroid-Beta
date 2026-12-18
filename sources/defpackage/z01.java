package defpackage;

import android.support.v4.media.session.MediaSessionCompat$Token;
public final class z01 {
    public final boolean a;
    public final int b;
    public boolean c;
    public boolean d;
    public final Object e;
    public final Object f;
    public final Object g;

    public z01(z2c z2cVar, int i, z01 z01Var, yj3 yj3Var, boolean z) {
        this.c = true;
        this.d = false;
        this.e = z2cVar;
        this.b = i;
        this.a = z;
        this.f = z01Var;
        this.g = yj3Var;
    }

    public z01(boolean z, int i, String str, String str2, MediaSessionCompat$Token mediaSessionCompat$Token, boolean z2, boolean z3) {
        this.a = z;
        this.b = i;
        this.f = str;
        this.g = str2;
        this.e = mediaSessionCompat$Token;
        this.c = z2;
        this.d = z3;
    }
}
