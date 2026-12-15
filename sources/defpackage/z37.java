package defpackage;
public final class z37 implements uw4 {
    public final byte a = 0;
    public final a37 b;
    public final boolean c;
    public final d47 d;

    public z37(d47 d47Var, a37 a37Var, boolean z) {
        this.d = d47Var;
        this.b = a37Var;
        this.c = z;
    }

    @Override
    public final void l(Throwable th) {
        switch (this.a) {
            case 0:
                jqd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    jqd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    jqd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                d47 d47Var = this.d;
                nmc.L(d47Var.t);
                if (this.c) {
                    d47Var.n(this.b);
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
        d47 d47Var = this.d;
        boolean z3 = this.c;
        a37 a37Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (d47Var.t.m0(16) && d47Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!d47Var.t.m0(31) && !d47Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    a37 q = d47Var.q(a37Var);
                    so8 so8Var = new so8();
                    so8Var.a.b(1);
                    to8 b2 = so8Var.b();
                    if (!z) {
                        if (!z2) {
                            jqd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            d47Var.e.getClass();
                            lu5 b3 = nye.b(new UnsupportedOperationException());
                            b3.b(new vw4(b3, new z37(d47Var, q, z3, b2), (byte) 0), new wg2(d47Var, (byte) 3));
                            return;
                        }
                    }
                    nmc.L(d47Var.t);
                    if (z3) {
                        d47Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                w4f.b(d47Var.t, (b37) obj);
                nmc.L(d47Var.t);
                if (z3) {
                    d47Var.n(a37Var);
                    return;
                }
                return;
        }
    }

    public z37(d47 d47Var, a37 a37Var, boolean z, to8 to8Var) {
        this.d = d47Var;
        this.b = a37Var;
        this.c = z;
    }
}
