package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class yw7 extends y97 {
    public final byte g;
    public final Object h;

    public yw7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null) {
                    MediaController.x().f0(qh7Var, ((float) (j / 1000)) / ((float) qh7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                n7g.v.b("onSeekTo %d", Long.valueOf(j));
                lq9 lq9Var = ((n7g) obj).n;
                if (lq9Var != null) {
                    lq9Var.q(new n97(j));
                    return;
                }
                return;
        }
    }

    @Override
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                int i2 = 2;
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                }
                xwa.F(i2);
                MusicPlayerService.g();
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null) {
                    musicPlayerService.a(qh7Var, false);
                    return;
                }
                return;
            default:
                super.M(i);
                return;
        }
    }

    @Override
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i != 1 && i != 2) {
                    if (xwa.J0) {
                        MediaController.x().j0(0);
                    }
                } else if (!xwa.J0) {
                    MediaController.x().j0(2);
                }
                ma7 ma7Var = MusicPlayerService.w;
                if (ma7Var != null) {
                    ma7Var.B0(xwa.J0 ? 1 : 0);
                }
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null) {
                    musicPlayerService.a(qh7Var, false);
                    return;
                }
                return;
            default:
                super.P(i);
                return;
        }
    }

    @Override
    public final void S() {
        switch (this.g) {
            case 0:
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null && qh7Var.U3()) {
                    MediaController.x().S(false);
                    return;
                }
                return;
            default:
                n7g.v.b("onSkipToNext", new Object[0]);
                lq9 lq9Var = ((n7g) this.h).n;
                if (lq9Var != null) {
                    rjf.e("Must be called from the main thread.");
                    if (!lq9Var.w()) {
                        lq9.t();
                        return;
                    } else {
                        lq9.x(new mxd(lq9Var, (byte) 2));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void V() {
        switch (this.g) {
            case 0:
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null && qh7Var.U3()) {
                    MediaController.x().T();
                    return;
                }
                return;
            default:
                n7g.v.b("onSkipToPrevious", new Object[0]);
                lq9 lq9Var = ((n7g) this.h).n;
                if (lq9Var != null) {
                    rjf.e("Must be called from the main thread.");
                    if (!lq9Var.w()) {
                        lq9.t();
                        return;
                    } else {
                        lq9.x(new mxd(lq9Var, (byte) 1));
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    xwa.F((xwa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    a50 a50Var = a50.R2;
                    if (a50Var != null) {
                        a50Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (xwa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    ma7 ma7Var = MusicPlayerService.w;
                    if (ma7Var != null) {
                        ma7Var.B0(xwa.J0 ? 1 : 0);
                    }
                    a50 a50Var2 = a50.R2;
                    if (a50Var2 != null) {
                        a50Var2.T0();
                    }
                }
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(qh7Var, false);
                    return;
                }
                return;
            default:
                n7g n7gVar = (n7g) obj;
                n7g.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -n7gVar.e.c;
                            lq9 lq9Var = n7gVar.n;
                            if (lq9Var != null) {
                                long min = Math.min(lq9Var.g(), Math.max(0L, lq9Var.a() + j));
                                lq9 lq9Var2 = n7gVar.n;
                                if (lq9Var2 != null) {
                                    lq9Var2.q(new n97(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            xra xraVar = n7gVar.d;
                            if (xraVar != null) {
                                xraVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            xra xraVar2 = n7gVar.d;
                            if (xraVar2 != null) {
                                xraVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = n7gVar.e.c;
                            lq9 lq9Var3 = n7gVar.n;
                            if (lq9Var3 != null) {
                                long min2 = Math.min(lq9Var3.g(), Math.max(0L, lq9Var3.a() + j2));
                                lq9 lq9Var4 = n7gVar.n;
                                if (lq9Var4 != null) {
                                    lq9Var4.q(new n97(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(n7gVar.g);
                n7gVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        lq9 lq9Var;
        switch (this.g) {
            case 1:
                n7g.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (lq9Var = ((n7g) this.h).n) != null) {
                        lq9Var.r();
                        return true;
                    }
                    return true;
                }
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                return;
            default:
                n7g.v.b("onPause", new Object[0]);
                lq9 lq9Var = ((n7g) this.h).n;
                if (lq9Var != null) {
                    lq9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                return;
            default:
                n7g.v.b("onPlay", new Object[0]);
                lq9 lq9Var = ((n7g) this.h).n;
                if (lq9Var != null) {
                    lq9Var.r();
                    return;
                }
                return;
        }
    }
}
