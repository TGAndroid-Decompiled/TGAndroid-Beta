package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class zl7 extends iz6 {
    public final byte g;
    public final Object h;

    public zl7(Object obj, byte b) {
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
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null) {
                    MediaController.z().k0(a77Var, ((float) (j / 1000)) / ((float) a77Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                ppf.v.b("onSeekTo %d", Long.valueOf(j));
                kd9 kd9Var = ((ppf) obj).n;
                if (kd9Var != null) {
                    kd9Var.q(new xy6(j));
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
                qia.D(i2);
                MusicPlayerService.g();
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null) {
                    musicPlayerService.a(a77Var, false);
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
                    if (qia.J0) {
                        MediaController.z().n0(0);
                    }
                } else if (!qia.J0) {
                    MediaController.z().n0(2);
                }
                wz6 wz6Var = MusicPlayerService.w;
                if (wz6Var != null) {
                    wz6Var.s0(qia.J0 ? 1 : 0);
                }
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null) {
                    musicPlayerService.a(a77Var, false);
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
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null && a77Var.I3()) {
                    MediaController.z().X(false);
                    return;
                }
                return;
            default:
                ppf.v.b("onSkipToNext", new Object[0]);
                kd9 kd9Var = ((ppf) this.h).n;
                if (kd9Var != null) {
                    r0f.e("Must be called from the main thread.");
                    if (!kd9Var.w()) {
                        kd9.t();
                        return;
                    } else {
                        kd9.x(new ffd(kd9Var, (byte) 2));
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
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null && a77Var.I3()) {
                    MediaController.z().Y();
                    return;
                }
                return;
            default:
                ppf.v.b("onSkipToPrevious", new Object[0]);
                kd9 kd9Var = ((ppf) this.h).n;
                if (kd9Var != null) {
                    r0f.e("Must be called from the main thread.");
                    if (!kd9Var.w()) {
                        kd9.t();
                        return;
                    } else {
                        kd9.x(new ffd(kd9Var, (byte) 1));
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
                    qia.D((qia.O0 + 1) % 3);
                    MusicPlayerService.g();
                    i20 i20Var = i20.S2;
                    if (i20Var != null) {
                        i20Var.Y0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (qia.J0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    wz6 wz6Var = MusicPlayerService.w;
                    if (wz6Var != null) {
                        wz6Var.s0(qia.J0 ? 1 : 0);
                    }
                    i20 i20Var2 = i20.S2;
                    if (i20Var2 != null) {
                        i20Var2.Y0();
                    }
                }
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(a77Var, false);
                    return;
                }
                return;
            default:
                ppf ppfVar = (ppf) obj;
                ppf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -ppfVar.e.c;
                            kd9 kd9Var = ppfVar.n;
                            if (kd9Var != null) {
                                long min = Math.min(kd9Var.g(), Math.max(0L, kd9Var.a() + j));
                                kd9 kd9Var2 = ppfVar.n;
                                if (kd9Var2 != null) {
                                    kd9Var2.q(new xy6(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            uda udaVar = ppfVar.d;
                            if (udaVar != null) {
                                udaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            uda udaVar2 = ppfVar.d;
                            if (udaVar2 != null) {
                                udaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = ppfVar.e.c;
                            kd9 kd9Var3 = ppfVar.n;
                            if (kd9Var3 != null) {
                                long min2 = Math.min(kd9Var3.g(), Math.max(0L, kd9Var3.a() + j2));
                                kd9 kd9Var4 = ppfVar.n;
                                if (kd9Var4 != null) {
                                    kd9Var4.q(new xy6(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(ppfVar.g);
                ppfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        kd9 kd9Var;
        switch (this.g) {
            case 1:
                ppf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (kd9Var = ((ppf) this.h).n) != null) {
                        kd9Var.r();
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
                ppf.v.b("onPause", new Object[0]);
                kd9 kd9Var = ((ppf) this.h).n;
                if (kd9Var != null) {
                    kd9Var.r();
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
                ppf.v.b("onPlay", new Object[0]);
                kd9 kd9Var = ((ppf) this.h).n;
                if (kd9Var != null) {
                    kd9Var.r();
                    return;
                }
                return;
        }
    }
}
