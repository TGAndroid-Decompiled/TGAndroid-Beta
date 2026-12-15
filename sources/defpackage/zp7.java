package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class zp7 extends h37 {
    public final byte g;
    public final Object h;

    public zp7(Object obj, byte b) {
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
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null) {
                    MediaController.y().f0(ab7Var, ((float) (j / 1000)) / ((float) ab7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                awf.v.b("onSeekTo %d", Long.valueOf(j));
                ui9 ui9Var = ((awf) obj).n;
                if (ui9Var != null) {
                    ui9Var.q(new v27(j));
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
                goa.D(i2);
                MusicPlayerService.g();
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null) {
                    musicPlayerService.a(ab7Var, false);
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
                    if (goa.J0) {
                        MediaController.y().j0(0);
                    }
                } else if (!goa.J0) {
                    MediaController.y().j0(2);
                }
                v37 v37Var = MusicPlayerService.w;
                if (v37Var != null) {
                    v37Var.r0(goa.J0 ? 1 : 0);
                }
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null) {
                    musicPlayerService.a(ab7Var, false);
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
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null && ab7Var.K3()) {
                    MediaController.y().S(false);
                    return;
                }
                return;
            default:
                awf.v.b("onSkipToNext", new Object[0]);
                ui9 ui9Var = ((awf) this.h).n;
                if (ui9Var != null) {
                    j7f.e("Must be called from the main thread.");
                    if (!ui9Var.w()) {
                        ui9.t();
                        return;
                    } else {
                        ui9.x(new qld(ui9Var, (byte) 2));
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
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null && ab7Var.K3()) {
                    MediaController.y().T();
                    return;
                }
                return;
            default:
                awf.v.b("onSkipToPrevious", new Object[0]);
                ui9 ui9Var = ((awf) this.h).n;
                if (ui9Var != null) {
                    j7f.e("Must be called from the main thread.");
                    if (!ui9Var.w()) {
                        ui9.t();
                        return;
                    } else {
                        ui9.x(new qld(ui9Var, (byte) 1));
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
                    goa.D((goa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (goa.J0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    v37 v37Var = MusicPlayerService.w;
                    if (v37Var != null) {
                        v37Var.r0(goa.J0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(ab7Var, false);
                    return;
                }
                return;
            default:
                awf awfVar = (awf) obj;
                awf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -awfVar.e.c;
                            ui9 ui9Var = awfVar.n;
                            if (ui9Var != null) {
                                long min = Math.min(ui9Var.g(), Math.max(0L, ui9Var.a() + j));
                                ui9 ui9Var2 = awfVar.n;
                                if (ui9Var2 != null) {
                                    ui9Var2.q(new v27(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            gja gjaVar = awfVar.d;
                            if (gjaVar != null) {
                                gjaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            gja gjaVar2 = awfVar.d;
                            if (gjaVar2 != null) {
                                gjaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = awfVar.e.c;
                            ui9 ui9Var3 = awfVar.n;
                            if (ui9Var3 != null) {
                                long min2 = Math.min(ui9Var3.g(), Math.max(0L, ui9Var3.a() + j2));
                                ui9 ui9Var4 = awfVar.n;
                                if (ui9Var4 != null) {
                                    ui9Var4.q(new v27(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(awfVar.g);
                awfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        ui9 ui9Var;
        switch (this.g) {
            case 1:
                awf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (ui9Var = ((awf) this.h).n) != null) {
                        ui9Var.r();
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
                MediaController.y().P(MediaController.y().v0, true);
                return;
            default:
                awf.v.b("onPause", new Object[0]);
                ui9 ui9Var = ((awf) this.h).n;
                if (ui9Var != null) {
                    ui9Var.r();
                    return;
                }
                return;
        }
    }

    @Override
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().Q(MediaController.y().v0);
                return;
            default:
                awf.v.b("onPlay", new Object[0]);
                ui9 ui9Var = ((awf) this.h).n;
                if (ui9Var != null) {
                    ui9Var.r();
                    return;
                }
                return;
        }
    }
}
