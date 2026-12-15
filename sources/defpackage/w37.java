package defpackage;
public final class w37 implements sw4 {
    public final byte a = 0;
    public final x27 b;
    public final boolean c;
    public final a47 d;

    public w37(a47 a47Var, x27 x27Var, boolean z) {
        this.d = a47Var;
        this.b = x27Var;
        this.c = z;
    }

    @Override
    public final void k(Throwable th) {
        switch (this.a) {
            case 0:
                zpd.d("MediaSessionImpl", "Failed calling onPlayRequested", th);
                return;
            default:
                if (th instanceof UnsupportedOperationException) {
                    zpd.g("MediaSessionImpl", "UnsupportedOperationException: Make sure to implement MediaSession.Callback.onPlaybackResumption() if you add a media button receiver to your manifest or if you implement the recent media item contract with your MediaLibraryService.", th);
                } else {
                    zpd.d("MediaSessionImpl", "Failure calling MediaSession.Callback.onPlaybackResumption(): " + th.getMessage(), th);
                }
                a47 a47Var = this.d;
                gmc.L(a47Var.t);
                if (this.c) {
                    a47Var.n(this.b);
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
        a47 a47Var = this.d;
        boolean z3 = this.c;
        x27 x27Var = this.b;
        switch (b) {
            case 0:
                if (((Boolean) obj).booleanValue()) {
                    if (a47Var.t.m0(16) && a47Var.t.u() != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!a47Var.t.m0(31) && !a47Var.t.m0(20)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    x27 q = a47Var.q(x27Var);
                    po8 po8Var = new po8();
                    po8Var.a.b(1);
                    qo8 b2 = po8Var.b();
                    if (!z) {
                        if (!z2) {
                            zpd.f("MediaSessionImpl", "Play requested without current MediaItem, but playback resumption prevented by missing available commands");
                        } else {
                            a47Var.e.getClass();
                            ju5 b3 = dye.b(new UnsupportedOperationException());
                            b3.b(new tw4(b3, new w37(a47Var, q, z3, b2), (byte) 0), new wg2(a47Var, (byte) 3));
                            return;
                        }
                    }
                    gmc.L(a47Var.t);
                    if (z3) {
                        a47Var.n(q);
                        return;
                    }
                    return;
                }
                return;
            default:
                m4f.b(a47Var.t, (y27) obj);
                gmc.L(a47Var.t);
                if (z3) {
                    a47Var.n(x27Var);
                    return;
                }
                return;
        }
    }

    public w37(a47 a47Var, x27 x27Var, boolean z, qo8 qo8Var) {
        this.d = a47Var;
        this.b = x27Var;
        this.c = z;
    }
}
