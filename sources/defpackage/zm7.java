package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class zm7 extends g07 {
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
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null) {
                    MediaController.z().k0(z77Var, ((float) (j / 1000)) / ((float) z77Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                sqf.v.b("onSeekTo %d", Long.valueOf(j));
                pe9 pe9Var = ((sqf) obj).n;
                if (pe9Var != null) {
                    pe9Var.q(new vz6(j));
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
                wja.D(i2);
                MusicPlayerService.g();
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null) {
                    musicPlayerService.a(z77Var, false);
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
                    if (wja.J0) {
                        MediaController.z().n0(0);
                    }
                } else if (!wja.J0) {
                    MediaController.z().n0(2);
                }
                u07 u07Var = MusicPlayerService.w;
                if (u07Var != null) {
                    u07Var.w0(wja.J0 ? 1 : 0);
                }
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null) {
                    musicPlayerService.a(z77Var, false);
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
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null && z77Var.I3()) {
                    MediaController.z().X(false);
                    return;
                }
                return;
            default:
                sqf.v.b("onSkipToNext", new Object[0]);
                pe9 pe9Var = ((sqf) this.h).n;
                if (pe9Var != null) {
                    x1f.e("Must be called from the main thread.");
                    if (!pe9Var.w()) {
                        pe9.t();
                        return;
                    } else {
                        pe9.x(new jgd(pe9Var, (byte) 2));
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
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null && z77Var.I3()) {
                    MediaController.z().Y();
                    return;
                }
                return;
            default:
                sqf.v.b("onSkipToPrevious", new Object[0]);
                pe9 pe9Var = ((sqf) this.h).n;
                if (pe9Var != null) {
                    x1f.e("Must be called from the main thread.");
                    if (!pe9Var.w()) {
                        pe9.t();
                        return;
                    } else {
                        pe9.x(new jgd(pe9Var, (byte) 1));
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
                    wja.D((wja.O0 + 1) % 3);
                    MusicPlayerService.g();
                    s20 s20Var = s20.O2;
                    if (s20Var != null) {
                        s20Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (wja.J0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    u07 u07Var = MusicPlayerService.w;
                    if (u07Var != null) {
                        u07Var.w0(wja.J0 ? 1 : 0);
                    }
                    s20 s20Var2 = s20.O2;
                    if (s20Var2 != null) {
                        s20Var2.S0();
                    }
                }
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(z77Var, false);
                    return;
                }
                return;
            default:
                sqf sqfVar = (sqf) obj;
                sqf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -sqfVar.e.c;
                            pe9 pe9Var = sqfVar.n;
                            if (pe9Var != null) {
                                long min = Math.min(pe9Var.g(), Math.max(0L, pe9Var.a() + j));
                                pe9 pe9Var2 = sqfVar.n;
                                if (pe9Var2 != null) {
                                    pe9Var2.q(new vz6(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            zea zeaVar = sqfVar.d;
                            if (zeaVar != null) {
                                zeaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            zea zeaVar2 = sqfVar.d;
                            if (zeaVar2 != null) {
                                zeaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = sqfVar.e.c;
                            pe9 pe9Var3 = sqfVar.n;
                            if (pe9Var3 != null) {
                                long min2 = Math.min(pe9Var3.g(), Math.max(0L, pe9Var3.a() + j2));
                                pe9 pe9Var4 = sqfVar.n;
                                if (pe9Var4 != null) {
                                    pe9Var4.q(new vz6(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(sqfVar.g);
                sqfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        pe9 pe9Var;
        switch (this.g) {
            case 1:
                sqf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (pe9Var = ((sqf) this.h).n) != null) {
                        pe9Var.r();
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
                sqf.v.b("onPause", new Object[0]);
                pe9 pe9Var = ((sqf) this.h).n;
                if (pe9Var != null) {
                    pe9Var.r();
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
                sqf.v.b("onPlay", new Object[0]);
                pe9 pe9Var = ((sqf) this.h).n;
                if (pe9Var != null) {
                    pe9Var.r();
                    return;
                }
                return;
        }
    }
}
