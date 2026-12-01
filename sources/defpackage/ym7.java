package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class ym7 extends g07 {
    public final byte g;
    public final Object h;

    public ym7(Object obj, byte b) {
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
                oqf.v.b("onSeekTo %d", Long.valueOf(j));
                le9 le9Var = ((oqf) obj).n;
                if (le9Var != null) {
                    le9Var.q(new vz6(j));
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
                sja.D(i2);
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
                    if (sja.J0) {
                        MediaController.z().n0(0);
                    }
                } else if (!sja.J0) {
                    MediaController.z().n0(2);
                }
                u07 u07Var = MusicPlayerService.w;
                if (u07Var != null) {
                    u07Var.w0(sja.J0 ? 1 : 0);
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
                oqf.v.b("onSkipToNext", new Object[0]);
                le9 le9Var = ((oqf) this.h).n;
                if (le9Var != null) {
                    t1f.e("Must be called from the main thread.");
                    if (!le9Var.w()) {
                        le9.t();
                        return;
                    } else {
                        le9.x(new fgd(le9Var, (byte) 2));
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
                oqf.v.b("onSkipToPrevious", new Object[0]);
                le9 le9Var = ((oqf) this.h).n;
                if (le9Var != null) {
                    t1f.e("Must be called from the main thread.");
                    if (!le9Var.w()) {
                        le9.t();
                        return;
                    } else {
                        le9.x(new fgd(le9Var, (byte) 1));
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
                    sja.D((sja.O0 + 1) % 3);
                    MusicPlayerService.g();
                    s20 s20Var = s20.O2;
                    if (s20Var != null) {
                        s20Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (sja.J0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    u07 u07Var = MusicPlayerService.w;
                    if (u07Var != null) {
                        u07Var.w0(sja.J0 ? 1 : 0);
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
                oqf oqfVar = (oqf) obj;
                oqf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -oqfVar.e.c;
                            le9 le9Var = oqfVar.n;
                            if (le9Var != null) {
                                long min = Math.min(le9Var.g(), Math.max(0L, le9Var.a() + j));
                                le9 le9Var2 = oqfVar.n;
                                if (le9Var2 != null) {
                                    le9Var2.q(new vz6(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            vea veaVar = oqfVar.d;
                            if (veaVar != null) {
                                veaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            vea veaVar2 = oqfVar.d;
                            if (veaVar2 != null) {
                                veaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = oqfVar.e.c;
                            le9 le9Var3 = oqfVar.n;
                            if (le9Var3 != null) {
                                long min2 = Math.min(le9Var3.g(), Math.max(0L, le9Var3.a() + j2));
                                le9 le9Var4 = oqfVar.n;
                                if (le9Var4 != null) {
                                    le9Var4.q(new vz6(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(oqfVar.g);
                oqfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        le9 le9Var;
        switch (this.g) {
            case 1:
                oqf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (le9Var = ((oqf) this.h).n) != null) {
                        le9Var.r();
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
                oqf.v.b("onPause", new Object[0]);
                le9 le9Var = ((oqf) this.h).n;
                if (le9Var != null) {
                    le9Var.r();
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
                oqf.v.b("onPlay", new Object[0]);
                le9 le9Var = ((oqf) this.h).n;
                if (le9Var != null) {
                    le9Var.r();
                    return;
                }
                return;
        }
    }
}
