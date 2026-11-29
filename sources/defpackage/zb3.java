package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
public final class zb3 extends Handler {
    public final byte a = 0;
    public boolean b;
    public final Object c;

    public zb3(ww6 ww6Var, Looper looper) {
        super(looper);
        this.c = ww6Var;
        this.b = false;
    }

    public final boolean a(Message message, nu6 nu6Var) {
        Throwable iOException;
        long min;
        ac3 ac3Var = (ac3) message.obj;
        if (ac3Var.b) {
            int i = ac3Var.e + 1;
            ac3Var.e = i;
            ((bc3) this.c).i.getClass();
            if (i <= 3) {
                hc6 hc6Var = new hc6(ac3Var.a, nu6Var.a, SystemClock.elapsedRealtime());
                hc6Var.d = nu6Var.b;
                hc6Var.e = nu6Var.c;
                hc6Var.f = SystemClock.elapsedRealtime() - ac3Var.c;
                hc6Var.g = nu6Var.d;
                ic6 ic6Var = new ic6(hc6Var);
                if (nu6Var.getCause() instanceof IOException) {
                    iOException = (IOException) nu6Var.getCause();
                } else {
                    iOException = new IOException(nu6Var.getCause());
                }
                iaf iafVar = ((bc3) this.c).i;
                int i2 = ac3Var.e;
                iafVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof q08) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof ek5) && !(iOException instanceof pc6) && (!(iOException instanceof s83) || ((s83) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((bc3) this.c).o) {
                        tk3 tk3Var = ((bc3) this.c).y;
                        if (tk3Var != null) {
                            ((hq5) tk3Var.b).c(ic6Var);
                        }
                    }
                    synchronized (this) {
                        if (this.b) {
                            return false;
                        }
                        sendMessageDelayed(Message.obtain(message), min);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final synchronized void b() {
        removeCallbacksAndMessages(null);
        this.b = true;
    }

    @Override
    public final void handleMessage(Message message) {
        mu6 mu6Var;
        ic6 ic6Var;
        switch (this.a) {
            case 0:
                ac3 ac3Var = (ac3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            bc3 bc3Var = (bc3) this.c;
                            mu6 o = bc3Var.k.o(bc3Var.l, (f74) ac3Var.d);
                            synchronized (((bc3) this.c).o) {
                                try {
                                    tk3 tk3Var = ((bc3) this.c).y;
                                    if (tk3Var != null && (ic6Var = o.b) != null) {
                                        hc6 a = ic6Var.a();
                                        a.a = ac3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - ac3Var.c;
                                        ((hq5) tk3Var.b).c(new ic6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        mu6Var = ((bc3) this.c).k.q((g74) ac3Var.d);
                    }
                } catch (nu6 e) {
                    boolean a2 = a(message, e);
                    mu6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    rid.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    mu6Var = e2;
                }
                iaf iafVar = ((bc3) this.c).i;
                long j = ac3Var.a;
                iafVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((bc3) this.c).n.obtainMessage(message.what, Pair.create(ac3Var.d, mu6Var)).sendToTarget();
                    }
                }
                return;
            default:
                ww6 ww6Var = (ww6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            oz6.C(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            ww6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            ww6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            yq6 yq6Var = (yq6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            oz6.C((Bundle) message.obj);
                            return;
                        case 8:
                            ww6Var.d();
                            return;
                        case 9:
                            ((Integer) message.obj).getClass();
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            ((Boolean) message.obj).getClass();
                            return;
                        case 12:
                            ((Integer) message.obj).getClass();
                            return;
                    }
                }
                return;
        }
    }

    public zb3(bc3 bc3Var, Looper looper) {
        super(looper);
        this.c = bc3Var;
    }
}
