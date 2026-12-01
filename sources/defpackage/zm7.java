package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class zm7 extends h07 {
    public final byte g;
    public final Object h;

    public zm7(Object obj, byte b) {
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
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null) {
                    MediaController.z().k0(a87Var, ((float) (j / 1000)) / ((float) a87Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                rqf.v.b("onSeekTo %d", Long.valueOf(j));
                oe9 oe9Var = ((rqf) obj).n;
                if (oe9Var != null) {
                    oe9Var.q(new wz6(j));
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
                vja.D(i2);
                MusicPlayerService.g();
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null) {
                    musicPlayerService.a(a87Var, false);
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
                    if (vja.J0) {
                        MediaController.z().n0(0);
                    }
                } else if (!vja.J0) {
                    MediaController.z().n0(2);
                }
                v07 v07Var = MusicPlayerService.w;
                if (v07Var != null) {
                    v07Var.w0(vja.J0 ? 1 : 0);
                }
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null) {
                    musicPlayerService.a(a87Var, false);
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
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null && a87Var.I3()) {
                    MediaController.z().X(false);
                    return;
                }
                return;
            default:
                rqf.v.b("onSkipToNext", new Object[0]);
                oe9 oe9Var = ((rqf) this.h).n;
                if (oe9Var != null) {
                    w1f.e("Must be called from the main thread.");
                    if (!oe9Var.w()) {
                        oe9.t();
                        return;
                    } else {
                        oe9.x(new igd(oe9Var, (byte) 2));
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
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null && a87Var.I3()) {
                    MediaController.z().Y();
                    return;
                }
                return;
            default:
                rqf.v.b("onSkipToPrevious", new Object[0]);
                oe9 oe9Var = ((rqf) this.h).n;
                if (oe9Var != null) {
                    w1f.e("Must be called from the main thread.");
                    if (!oe9Var.w()) {
                        oe9.t();
                        return;
                    } else {
                        oe9.x(new igd(oe9Var, (byte) 1));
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
                    vja.D((vja.O0 + 1) % 3);
                    MusicPlayerService.g();
                    s20 s20Var = s20.O2;
                    if (s20Var != null) {
                        s20Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (vja.J0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    v07 v07Var = MusicPlayerService.w;
                    if (v07Var != null) {
                        v07Var.w0(vja.J0 ? 1 : 0);
                    }
                    s20 s20Var2 = s20.O2;
                    if (s20Var2 != null) {
                        s20Var2.S0();
                    }
                }
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(a87Var, false);
                    return;
                }
                return;
            default:
                rqf rqfVar = (rqf) obj;
                rqf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -rqfVar.e.c;
                            oe9 oe9Var = rqfVar.n;
                            if (oe9Var != null) {
                                long min = Math.min(oe9Var.g(), Math.max(0L, oe9Var.a() + j));
                                oe9 oe9Var2 = rqfVar.n;
                                if (oe9Var2 != null) {
                                    oe9Var2.q(new wz6(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            yea yeaVar = rqfVar.d;
                            if (yeaVar != null) {
                                yeaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            yea yeaVar2 = rqfVar.d;
                            if (yeaVar2 != null) {
                                yeaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = rqfVar.e.c;
                            oe9 oe9Var3 = rqfVar.n;
                            if (oe9Var3 != null) {
                                long min2 = Math.min(oe9Var3.g(), Math.max(0L, oe9Var3.a() + j2));
                                oe9 oe9Var4 = rqfVar.n;
                                if (oe9Var4 != null) {
                                    oe9Var4.q(new wz6(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(rqfVar.g);
                rqfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        oe9 oe9Var;
        switch (this.g) {
            case 1:
                rqf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (oe9Var = ((rqf) this.h).n) != null) {
                        oe9Var.r();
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
                MediaController.z().U(MediaController.z().v0, true);
                return;
            default:
                rqf.v.b("onPause", new Object[0]);
                oe9 oe9Var = ((rqf) this.h).n;
                if (oe9Var != null) {
                    oe9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0);
                return;
            default:
                rqf.v.b("onPlay", new Object[0]);
                oe9 oe9Var = ((rqf) this.h).n;
                if (oe9Var != null) {
                    oe9Var.r();
                    return;
                }
                return;
        }
    }
}
