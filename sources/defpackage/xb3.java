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
public final class xb3 extends Handler {
    public final byte a = 1;
    public boolean b;
    public final Object c;

    public xb3(by6 by6Var, Looper looper) {
        super(looper);
        this.c = by6Var;
        this.b = false;
    }

    public final boolean a(Message message, sv6 sv6Var) {
        Throwable iOException;
        long min;
        yb3 yb3Var = (yb3) message.obj;
        if (yb3Var.b) {
            int i = yb3Var.e + 1;
            yb3Var.e = i;
            ((zb3) this.c).i.getClass();
            if (i <= 3) {
                nd6 nd6Var = new nd6(yb3Var.a, sv6Var.a, SystemClock.elapsedRealtime());
                nd6Var.d = sv6Var.b;
                nd6Var.e = sv6Var.c;
                nd6Var.f = SystemClock.elapsedRealtime() - yb3Var.c;
                nd6Var.g = sv6Var.d;
                od6 od6Var = new od6(nd6Var);
                if (sv6Var.getCause() instanceof IOException) {
                    iOException = (IOException) sv6Var.getCause();
                } else {
                    iOException = new IOException(sv6Var.getCause());
                }
                rcf rcfVar = ((zb3) this.c).i;
                int i2 = yb3Var.e;
                rcfVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof q28) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof kl5) && !(iOException instanceof vd6) && (!(iOException instanceof q83) || ((q83) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((zb3) this.c).o) {
                        li4 li4Var = ((zb3) this.c).y;
                        if (li4Var != null) {
                            ((lr5) li4Var.b).c(od6Var);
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
        rv6 rv6Var;
        od6 od6Var;
        switch (this.a) {
            case 0:
                yb3 yb3Var = (yb3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            zb3 zb3Var = (zb3) this.c;
                            rv6 p = zb3Var.k.p(zb3Var.l, (h74) yb3Var.d);
                            synchronized (((zb3) this.c).o) {
                                try {
                                    li4 li4Var = ((zb3) this.c).y;
                                    if (li4Var != null && (od6Var = p.b) != null) {
                                        nd6 a = od6Var.a();
                                        a.a = yb3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - yb3Var.c;
                                        ((lr5) li4Var.b).c(new od6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        rv6Var = ((zb3) this.c).k.q((i74) yb3Var.d);
                    }
                } catch (sv6 e) {
                    boolean a2 = a(message, e);
                    rv6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    bld.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    rv6Var = e2;
                }
                rcf rcfVar = ((zb3) this.c).i;
                long j = yb3Var.a;
                rcfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((zb3) this.c).n.obtainMessage(message.what, Pair.create(yb3Var.d, rv6Var)).sendToTarget();
                    }
                }
                return;
            default:
                by6 by6Var = (by6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            u07.E(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            by6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            by6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            es6 es6Var = (es6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            u07.E((Bundle) message.obj);
                            return;
                        case 8:
                            by6Var.d();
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

    public xb3(zb3 zb3Var, Looper looper) {
        super(looper);
        this.c = zb3Var;
    }
}
