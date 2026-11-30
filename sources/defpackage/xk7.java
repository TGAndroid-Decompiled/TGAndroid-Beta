package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class xk7 extends hy6 {
    public final byte g;
    public final Object h;

    public xk7(Object obj, byte b) {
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
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null) {
                    MediaController.z().l0(y57Var, ((float) (j / 1000)) / ((float) y57Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                xnf.v.b("onSeekTo %d", Long.valueOf(j));
                dc9 dc9Var = ((xnf) obj).n;
                if (dc9Var != null) {
                    dc9Var.q(new wx6(j));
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
                kha.D(i2);
                MusicPlayerService.g();
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null) {
                    musicPlayerService.a(y57Var, false);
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
                    if (kha.J0) {
                        MediaController.z().o0(0);
                    }
                } else if (!kha.J0) {
                    MediaController.z().o0(2);
                }
                vy6 vy6Var = MusicPlayerService.w;
                if (vy6Var != null) {
                    vy6Var.v0(kha.J0 ? 1 : 0);
                }
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null) {
                    musicPlayerService.a(y57Var, false);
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
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null && y57Var.I3()) {
                    MediaController.z().Y(false);
                    return;
                }
                return;
            default:
                xnf.v.b("onSkipToNext", new Object[0]);
                dc9 dc9Var = ((xnf) this.h).n;
                if (dc9Var != null) {
                    vye.e("Must be called from the main thread.");
                    if (!dc9Var.w()) {
                        dc9.t();
                        return;
                    } else {
                        dc9.x(new ndd(dc9Var, (byte) 2));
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
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null && y57Var.I3()) {
                    MediaController.z().Z();
                    return;
                }
                return;
            default:
                xnf.v.b("onSkipToPrevious", new Object[0]);
                dc9 dc9Var = ((xnf) this.h).n;
                if (dc9Var != null) {
                    vye.e("Must be called from the main thread.");
                    if (!dc9Var.w()) {
                        dc9.t();
                        return;
                    } else {
                        dc9.x(new ndd(dc9Var, (byte) 1));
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
                    kha.D((kha.O0 + 1) % 3);
                    MusicPlayerService.g();
                    i20 i20Var = i20.S2;
                    if (i20Var != null) {
                        i20Var.Y0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (kha.J0) {
                        MediaController.z().o0(0);
                    } else {
                        MediaController.z().o0(2);
                    }
                    vy6 vy6Var = MusicPlayerService.w;
                    if (vy6Var != null) {
                        vy6Var.v0(kha.J0 ? 1 : 0);
                    }
                    i20 i20Var2 = i20.S2;
                    if (i20Var2 != null) {
                        i20Var2.Y0();
                    }
                }
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(y57Var, false);
                    return;
                }
                return;
            default:
                xnf xnfVar = (xnf) obj;
                xnf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -xnfVar.e.c;
                            dc9 dc9Var = xnfVar.n;
                            if (dc9Var != null) {
                                long min = Math.min(dc9Var.g(), Math.max(0L, dc9Var.a() + j));
                                dc9 dc9Var2 = xnfVar.n;
                                if (dc9Var2 != null) {
                                    dc9Var2.q(new wx6(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            oca ocaVar = xnfVar.d;
                            if (ocaVar != null) {
                                ocaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            oca ocaVar2 = xnfVar.d;
                            if (ocaVar2 != null) {
                                ocaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = xnfVar.e.c;
                            dc9 dc9Var3 = xnfVar.n;
                            if (dc9Var3 != null) {
                                long min2 = Math.min(dc9Var3.g(), Math.max(0L, dc9Var3.a() + j2));
                                dc9 dc9Var4 = xnfVar.n;
                                if (dc9Var4 != null) {
                                    dc9Var4.q(new wx6(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(xnfVar.g);
                xnfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        dc9 dc9Var;
        switch (this.g) {
            case 1:
                xnf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (dc9Var = ((xnf) this.h).n) != null) {
                        dc9Var.r();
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
                MediaController.z().V(MediaController.z().v0, true);
                return;
            default:
                xnf.v.b("onPause", new Object[0]);
                dc9 dc9Var = ((xnf) this.h).n;
                if (dc9Var != null) {
                    dc9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().W(MediaController.z().v0);
                return;
            default:
                xnf.v.b("onPlay", new Object[0]);
                dc9 dc9Var = ((xnf) this.h).n;
                if (dc9Var != null) {
                    dc9Var.r();
                    return;
                }
                return;
        }
    }
}
