package defpackage;
public final class z37 implements yx4 {
    public final byte a = 0;
    public final c37 b;
    public final boolean c;
    public final d47 d;

    public z37(d47 d47Var, c37 c37Var, boolean z) {
        this.d = d47Var;
        this.b = c37Var;
        this.c = z;
    }

    @Override
    public final void h(Throwable th) {
        switch (this.a) {
            case 0:
                cdg.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    cdg.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    cdg.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                d47 d47Var = this.d;
                t7f.N(d47Var.t);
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
        c37 c37Var = this.b;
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
                    c37 q = d47Var.q(c37Var);
                    ko8 ko8Var = new ko8();
                    ko8Var.a.c(1);
                    lo8 b2 = ko8Var.b();
                    if (!z) {
                        if (!z2) {
                            cdg.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            d47Var.e.getClass();
                            ru5 b3 = bmh.b(new UnsupportedOperationException());
                            b3.b(new zx4(b3, new z37(d47Var, q, z3, b2), (byte) 0), new ig2(d47Var, (byte) 2));
                            return;
                        }
                    }
                    t7f.N(d47Var.t);
                    if (z3) {
                        d47Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                dsh.b(d47Var.t, (d37) obj);
                t7f.N(d47Var.t);
                if (z3) {
                    d47Var.n(c37Var);
                    return;
                }
                return;
        }
    }

    public z37(d47 d47Var, c37 c37Var, boolean z, lo8 lo8Var) {
        this.d = d47Var;
        this.b = c37Var;
        this.c = z;
    }
}
