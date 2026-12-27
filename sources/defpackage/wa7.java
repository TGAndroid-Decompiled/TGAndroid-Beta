package defpackage;
public final class wa7 implements y15 {
    public final byte a = 0;
    public final z97 b;
    public final boolean c;
    public final ab7 d;

    public wa7(ab7 ab7Var, z97 z97Var, boolean z) {
        this.d = ab7Var;
        this.b = z97Var;
        this.c = z;
    }

    @Override
    public final void g(Throwable th) {
        switch (this.a) {
            case 0:
                rmf.e("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    rmf.h("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    rmf.e("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                ab7 ab7Var = this.d;
                ghe.N(ab7Var.t);
                if (this.c) {
                    ab7Var.n(this.b);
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
        ab7 ab7Var = this.d;
        boolean z3 = this.c;
        z97 z97Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (ab7Var.t.m0(16) && ab7Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!ab7Var.t.m0(31) && !ab7Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    z97 q = ab7Var.q(z97Var);
                    uw8 uw8Var = new uw8();
                    uw8Var.a.b(1);
                    vw8 b2 = uw8Var.b();
                    if (!z) {
                        if (!z2) {
                            rmf.g("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            ab7Var.e.getClass();
                            h06 b3 = kvg.b(new UnsupportedOperationException());
                            b3.b(new z15(b3, new wa7(ab7Var, q, z3, b2), (byte) 0), new ui2(ab7Var, (byte) 2));
                            return;
                        }
                    }
                    ghe.N(ab7Var.t);
                    if (z3) {
                        ab7Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                l1h.b(ab7Var.t, (aa7) obj);
                ghe.N(ab7Var.t);
                if (z3) {
                    ab7Var.n(z97Var);
                    return;
                }
                return;
        }
    }

    public wa7(ab7 ab7Var, z97 z97Var, boolean z, vw8 vw8Var) {
        this.d = ab7Var;
        this.b = z97Var;
        this.c = z;
    }
}
