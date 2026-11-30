package defpackage;
public final class yy6 implements tt4 {
    public final byte a = 0;
    public final by6 b;
    public final boolean c;
    public final cz6 d;

    public yy6(cz6 cz6Var, by6 by6Var, boolean z) {
        this.d = cz6Var;
        this.b = by6Var;
        this.c = z;
    }

    @Override
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                bid.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    bid.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    bid.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                cz6 cz6Var = this.d;
                xec.L(cz6Var.t);
                if (this.c) {
                    cz6Var.n(this.b);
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
        cz6 cz6Var = this.d;
        boolean z3 = this.c;
        by6 by6Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (cz6Var.t.m0(16) && cz6Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!cz6Var.t.m0(31) && !cz6Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    by6 q = cz6Var.q(by6Var);
                    ai8 ai8Var = new ai8();
                    ai8Var.a.b(1);
                    bi8 b2 = ai8Var.b();
                    if (!z) {
                        if (!z2) {
                            bid.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            cz6Var.e.getClass();
                            bp5 b3 = cqe.b(new UnsupportedOperationException());
                            b3.b(new ut4(b3, new yy6(cz6Var, q, z3, b2), (byte) 0), new ye2(cz6Var, (byte) 3));
                            return;
                        }
                    }
                    xec.L(cz6Var.t);
                    if (z3) {
                        cz6Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                lwe.b(cz6Var.t, (cy6) obj);
                xec.L(cz6Var.t);
                if (z3) {
                    cz6Var.n(by6Var);
                    return;
                }
                return;
        }
    }

    public yy6(cz6 cz6Var, by6 by6Var, boolean z, bi8 bi8Var) {
        this.d = cz6Var;
        this.b = by6Var;
        this.c = z;
    }
}
