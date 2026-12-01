package defpackage;
public final class y07 implements vu4 {
    public final byte a = 0;
    public final b07 b;
    public final boolean c;
    public final c17 d;

    public y07(c17 c17Var, b07 b07Var, boolean z) {
        this.d = c17Var;
        this.b = b07Var;
        this.c = z;
    }

    @Override
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                ald.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    ald.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    ald.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                c17 c17Var = this.d;
                jhc.L(c17Var.t);
                if (this.c) {
                    c17Var.n(this.b);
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
        c17 c17Var = this.d;
        boolean z3 = this.c;
        b07 b07Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (c17Var.t.m0(16) && c17Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!c17Var.t.m0(31) && !c17Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    b07 q = c17Var.q(b07Var);
                    mk8 mk8Var = new mk8();
                    mk8Var.a.b(1);
                    nk8 b2 = mk8Var.b();
                    if (!z) {
                        if (!z2) {
                            ald.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            c17Var.e.getClass();
                            cr5 b3 = ete.b(new UnsupportedOperationException());
                            b3.b(new wu4(b3, new y07(c17Var, q, z3, b2), (byte) 0), new sf2(c17Var, (byte) 3));
                            return;
                        }
                    }
                    jhc.L(c17Var.t);
                    if (z3) {
                        c17Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                lze.b(c17Var.t, (c07) obj);
                jhc.L(c17Var.t);
                if (z3) {
                    c17Var.n(b07Var);
                    return;
                }
                return;
        }
    }

    public y07(c17 c17Var, b07 b07Var, boolean z, nk8 nk8Var) {
        this.d = c17Var;
        this.b = b07Var;
        this.c = z;
    }
}
