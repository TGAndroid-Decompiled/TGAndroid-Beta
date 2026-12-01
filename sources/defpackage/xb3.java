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

    public xb3(cy6 cy6Var, Looper looper) {
        super(looper);
        this.c = cy6Var;
        this.b = false;
    }

    public final boolean a(Message message, tv6 tv6Var) {
        Throwable iOException;
        long min;
        yb3 yb3Var = (yb3) message.obj;
        if (yb3Var.b) {
            int i = yb3Var.e + 1;
            yb3Var.e = i;
            ((zb3) this.c).i.getClass();
            if (i <= 3) {
                od6 od6Var = new od6(yb3Var.a, tv6Var.a, SystemClock.elapsedRealtime());
                od6Var.d = tv6Var.b;
                od6Var.e = tv6Var.c;
                od6Var.f = SystemClock.elapsedRealtime() - yb3Var.c;
                od6Var.g = tv6Var.d;
                pd6 pd6Var = new pd6(od6Var);
                if (tv6Var.getCause() instanceof IOException) {
                    iOException = (IOException) tv6Var.getCause();
                } else {
                    iOException = new IOException(tv6Var.getCause());
                }
                qcf qcfVar = ((zb3) this.c).i;
                int i2 = yb3Var.e;
                qcfVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof p28) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof ll5) && !(iOException instanceof wd6) && (!(iOException instanceof q83) || ((q83) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((zb3) this.c).o) {
                        mi4 mi4Var = ((zb3) this.c).y;
                        if (mi4Var != null) {
                            ((mr5) mi4Var.b).c(pd6Var);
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
        sv6 sv6Var;
        pd6 pd6Var;
        switch (this.a) {
            case 0:
                yb3 yb3Var = (yb3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            zb3 zb3Var = (zb3) this.c;
                            sv6 p = zb3Var.k.p(zb3Var.l, (i74) yb3Var.d);
                            synchronized (((zb3) this.c).o) {
                                try {
                                    mi4 mi4Var = ((zb3) this.c).y;
                                    if (mi4Var != null && (pd6Var = p.b) != null) {
                                        od6 a = pd6Var.a();
                                        a.a = yb3Var.a;
                                        a.f = SystemClock.elapsedRealtime() - yb3Var.c;
                                        ((mr5) mi4Var.b).c(new pd6(a));
                                    }
                                } finally {
                                }
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        sv6Var = ((zb3) this.c).k.q((j74) yb3Var.d);
                    }
                } catch (tv6 e) {
                    boolean a2 = a(message, e);
                    sv6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    ald.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    sv6Var = e2;
                }
                qcf qcfVar = ((zb3) this.c).i;
                long j = yb3Var.a;
                qcfVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((zb3) this.c).n.obtainMessage(message.what, Pair.create(yb3Var.d, sv6Var)).sendToTarget();
                    }
                }
                return;
            default:
                cy6 cy6Var = (cy6) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            v07.E(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            cy6Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            cy6Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            fs6 fs6Var = (fs6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            v07.E((Bundle) message.obj);
                            return;
                        case 8:
                            cy6Var.d();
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
