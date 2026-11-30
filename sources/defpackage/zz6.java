package defpackage;
public final class zz6 implements yt4 {
    public final byte a = 0;
    public final cz6 b;
    public final boolean c;
    public final d07 d;

    public zz6(d07 d07Var, cz6 cz6Var, boolean z) {
        this.d = d07Var;
        this.b = cz6Var;
        this.c = z;
    }

    @Override
    public final void j(Throwable th) {
        switch (this.a) {
            case 0:
                xjd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    xjd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    xjd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                d07 d07Var = this.d;
                egc.L(d07Var.t);
                if (this.c) {
                    d07Var.n(this.b);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        boolean z;
        boolean z2;
        byte b = this.a;
        d07 d07Var = this.d;
        boolean z3 = this.c;
        cz6 cz6Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (d07Var.t.m0(16) && d07Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!d07Var.t.m0(31) && !d07Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    cz6 q = d07Var.q(cz6Var);
                    ij8 ij8Var = new ij8();
                    ij8Var.a.b(1);
                    jj8 b2 = ij8Var.b();
                    if (!z) {
                        if (!z2) {
                            xjd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            d07Var.e.getClass();
                            fq5 b3 = zre.b(new UnsupportedOperationException());
                            b3.b(new zt4(b3, new zz6(d07Var, q, z3, b2), (byte) 0), new ze2(d07Var, (byte) 3));
                            return;
                        }
                    }
                    egc.L(d07Var.t);
                    if (z3) {
                        d07Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                iye.b(d07Var.t, (dz6) obj);
                egc.L(d07Var.t);
                if (z3) {
                    d07Var.n(cz6Var);
                    return;
                }
                return;
        }
    }

    public zz6(d07 d07Var, cz6 cz6Var, boolean z, jj8 jj8Var) {
        this.d = d07Var;
        this.b = cz6Var;
        this.c = z;
    }
}
