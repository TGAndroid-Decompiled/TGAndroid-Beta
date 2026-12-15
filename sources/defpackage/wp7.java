package defpackage;

import android.content.Intent;
import android.view.KeyEvent;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
public final class wp7 extends e37 {
    public final byte g;
    public final Object h;

    public wp7(Object obj, byte b) {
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
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null) {
                    MediaController.y().f0(xa7Var, ((float) (j / 1000)) / ((float) xa7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    return;
                }
                return;
            default:
                qvf.v.b("onSeekTo %d", Long.valueOf(j));
                ri9 ri9Var = ((qvf) obj).n;
                if (ri9Var != null) {
                    ri9Var.q(new s27(j));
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
                doa.D(i2);
                MusicPlayerService.g();
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null) {
                    musicPlayerService.a(xa7Var, false);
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
                    if (doa.J0) {
                        MediaController.y().j0(0);
                    }
                } else if (!doa.J0) {
                    MediaController.y().j0(2);
                }
                s37 s37Var = MusicPlayerService.w;
                if (s37Var != null) {
                    s37Var.r0(doa.J0 ? 1 : 0);
                }
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null) {
                    musicPlayerService.a(xa7Var, false);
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
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null && xa7Var.K3()) {
                    MediaController.y().S(false);
                    return;
                }
                return;
            default:
                qvf.v.b("onSkipToNext", new Object[0]);
                ri9 ri9Var = ((qvf) this.h).n;
                if (ri9Var != null) {
                    z6f.e("Must be called from the main thread.");
                    if (!ri9Var.w()) {
                        ri9.t();
                        return;
                    } else {
                        ri9.x(new hld(ri9Var, (byte) 2));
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
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null && xa7Var.K3()) {
                    MediaController.y().T();
                    return;
                }
                return;
            default:
                qvf.v.b("onSkipToPrevious", new Object[0]);
                ri9 ri9Var = ((qvf) this.h).n;
                if (ri9Var != null) {
                    z6f.e("Must be called from the main thread.");
                    if (!ri9Var.w()) {
                        ri9.t();
                        return;
                    } else {
                        ri9.x(new hld(ri9Var, (byte) 1));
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
                    doa.D((doa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (doa.J0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    s37 s37Var = MusicPlayerService.w;
                    if (s37Var != null) {
                        s37Var.r0(doa.J0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(xa7Var, false);
                    return;
                }
                return;
            default:
                qvf qvfVar = (qvf) obj;
                qvf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals("com.google.android.gms.cast.framework.action.REWIND")) {
                            long j = -qvfVar.e.c;
                            ri9 ri9Var = qvfVar.n;
                            if (ri9Var != null) {
                                long min = Math.min(ri9Var.g(), Math.max(0L, ri9Var.a() + j));
                                ri9 ri9Var2 = qvfVar.n;
                                if (ri9Var2 != null) {
                                    ri9Var2.q(new s27(min));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                    case -668151673:
                        if (str.equals("com.google.android.gms.cast.framework.action.STOP_CASTING")) {
                            dja djaVar = qvfVar.d;
                            if (djaVar != null) {
                                djaVar.b(true);
                                return;
                            }
                            return;
                        }
                        break;
                    case -124479363:
                        if (str.equals("com.google.android.gms.cast.framework.action.DISCONNECT")) {
                            dja djaVar2 = qvfVar.d;
                            if (djaVar2 != null) {
                                djaVar2.b(false);
                                return;
                            }
                            return;
                        }
                        break;
                    case 1362116196:
                        if (str.equals("com.google.android.gms.cast.framework.action.FORWARD")) {
                            long j2 = qvfVar.e.c;
                            ri9 ri9Var3 = qvfVar.n;
                            if (ri9Var3 != null) {
                                long min2 = Math.min(ri9Var3.g(), Math.max(0L, ri9Var3.a() + j2));
                                ri9 ri9Var4 = qvfVar.n;
                                if (ri9Var4 != null) {
                                    ri9Var4.q(new s27(min2));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(qvfVar.g);
                qvfVar.a.sendBroadcast(intent);
                return;
        }
    }

    @Override
    public final boolean i(Intent intent) {
        ri9 ri9Var;
        switch (this.g) {
            case 1:
                qvf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent != null) {
                    if ((keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 126) && (ri9Var = ((qvf) this.h).n) != null) {
                        ri9Var.r();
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
                qvf.v.b("onPause", new Object[0]);
                ri9 ri9Var = ((qvf) this.h).n;
                if (ri9Var != null) {
                    ri9Var.r();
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
                qvf.v.b("onPlay", new Object[0]);
                ri9 ri9Var = ((qvf) this.h).n;
                if (ri9Var != null) {
                    ri9Var.r();
                    return;
                }
                return;
        }
    }
}
