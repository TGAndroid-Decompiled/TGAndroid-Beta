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
public final class xf3 extends Handler {
    public final byte a = 1;
    public boolean b;
    public final Object c;

    public xf3(b87 b87Var, Looper looper) {
        super(looper);
        this.c = b87Var;
        this.b = false;
    }

    public final boolean a(Message message, v57 v57Var) {
        Throwable iOException;
        long min;
        yf3 yf3Var = (yf3) message.obj;
        if (yf3Var.b) {
            int i = yf3Var.e + 1;
            yf3Var.e = i;
            ((zf3) this.c).i.getClass();
            if (i <= 3) {
                jn6 jn6Var = new jn6(yf3Var.a, v57Var.a, SystemClock.elapsedRealtime());
                jn6Var.d = v57Var.b;
                jn6Var.e = v57Var.c;
                jn6Var.f = SystemClock.elapsedRealtime() - yf3Var.c;
                jn6Var.g = v57Var.d;
                kn6 kn6Var = new kn6(jn6Var);
                if (v57Var.getCause() instanceof IOException) {
                    iOException = (IOException) v57Var.getCause();
                } else {
                    iOException = new IOException(v57Var.getCause());
                }
                yhg yhgVar = ((zf3) this.c).i;
                int i2 = yf3Var.e;
                yhgVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof we8) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof mu5) && !(iOException instanceof rn6) && (!(iOException instanceof hc3) || ((hc3) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((zf3) this.c).o) {
                        zo4 zo4Var = ((zf3) this.c).y;
                        if (zo4Var != null) {
                            ((r06) zo4Var.b).c(kn6Var);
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
        u57 u57Var;
        kn6 kn6Var;
        switch (this.a) {
            case 0:
                yf3 yf3Var = (yf3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            zf3 zf3Var = (zf3) this.c;
                            u57 m = zf3Var.k.m(zf3Var.l, (zc4) yf3Var.d);
                            synchronized (((zf3) this.c).o) {
                                zo4 zo4Var = ((zf3) this.c).y;
                                if (zo4Var != null && (kn6Var = m.b) != null) {
                                    jn6 a = kn6Var.a();
                                    a.a = yf3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - yf3Var.c;
                                    ((r06) zo4Var.b).c(new kn6(a));
                                }
                            }
                            u57Var = m;
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        u57Var = ((zf3) this.c).k.n((ad4) yf3Var.d);
                    }
                } catch (v57 e) {
                    boolean a2 = a(message, e);
                    u57Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    rmf.h("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    u57Var = e2;
                }
                yhg yhgVar = ((zf3) this.c).i;
                long j = yf3Var.a;
                yhgVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((zf3) this.c).n.obtainMessage(message.what, Pair.create(yf3Var.d, u57Var)).sendToTarget();
                    }
                }
                return;
            default:
                b87 b87Var = (b87) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            ta7.B(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            b87Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            b87Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            g27 g27Var = (g27) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            ta7.B((Bundle) message.obj);
                            return;
                        case 8:
                            b87Var.d();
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

    public xf3(zf3 zf3Var, Looper looper) {
        super(looper);
        this.c = zf3Var;
    }
}
