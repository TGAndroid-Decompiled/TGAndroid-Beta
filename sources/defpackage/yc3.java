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
public final class yc3 extends Handler {
    public final byte a = 0;
    public boolean b;
    public final Object c;

    public yc3(f07 f07Var, Looper looper) {
        super(looper);
        this.c = f07Var;
        this.b = false;
    }

    public final boolean a(Message message, wx6 wx6Var) {
        Throwable iOException;
        long min;
        zc3 zc3Var = (zc3) message.obj;
        if (zc3Var.b) {
            int i = zc3Var.e + 1;
            zc3Var.e = i;
            ((ad3) this.c).i.getClass();
            if (i <= 3) {
                cg6 cg6Var = new cg6(zc3Var.a, wx6Var.a, SystemClock.elapsedRealtime());
                cg6Var.d = wx6Var.b;
                cg6Var.e = wx6Var.c;
                cg6Var.f = SystemClock.elapsedRealtime() - zc3Var.c;
                cg6Var.g = wx6Var.d;
                dg6 dg6Var = new dg6(cg6Var);
                if (wx6Var.getCause() instanceof IOException) {
                    iOException = (IOException) wx6Var.getCause();
                } else {
                    iOException = new IOException(wx6Var.getCause());
                }
                wff wffVar = ((ad3) this.c).i;
                int i2 = zc3Var.e;
                wffVar.getClass();
                while (iOException != null) {
                    if (!(iOException instanceof r58) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof wn5) && !(iOException instanceof kg6) && (!(iOException instanceof r93) || ((r93) iOException).a != 2008)) {
                        iOException = iOException.getCause();
                    } else {
                        min = -9223372036854775807L;
                        break;
                    }
                }
                min = Math.min((i2 - 1) * 1000, 5000);
                if (min != -9223372036854775807L) {
                    synchronized (((ad3) this.c).o) {
                        fj4 fj4Var = ((ad3) this.c).y;
                        if (fj4Var != null) {
                            ((yt5) fj4Var.b).c(dg6Var);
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
        vx6 vx6Var;
        dg6 dg6Var;
        switch (this.a) {
            case 0:
                zc3 zc3Var = (zc3) message.obj;
                try {
                    int i = message.what;
                    if (i != 1) {
                        if (i == 2) {
                            ad3 ad3Var = (ad3) this.c;
                            vx6 o = ad3Var.k.o(ad3Var.l, (j84) zc3Var.d);
                            synchronized (((ad3) this.c).o) {
                                fj4 fj4Var = ((ad3) this.c).y;
                                if (fj4Var != null && (dg6Var = o.b) != null) {
                                    cg6 a = dg6Var.a();
                                    a.a = zc3Var.a;
                                    a.f = SystemClock.elapsedRealtime() - zc3Var.c;
                                    ((yt5) fj4Var.b).c(new dg6(a));
                                }
                            }
                            vx6Var = o;
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        vx6Var = ((ad3) this.c).k.r((k84) zc3Var.d);
                    }
                } catch (wx6 e) {
                    boolean a2 = a(message, e);
                    vx6Var = e;
                    if (a2) {
                        return;
                    }
                } catch (Exception e2) {
                    hod.g("DefaultDrmSession", "Key/provisioning request produced an unexpected exception. Not retrying.", e2);
                    vx6Var = e2;
                }
                wff wffVar = ((ad3) this.c).i;
                long j = zc3Var.a;
                wffVar.getClass();
                synchronized (this) {
                    if (!this.b) {
                        ((ad3) this.c).n.obtainMessage(message.what, Pair.create(zc3Var.d, vx6Var)).sendToTarget();
                    }
                }
                return;
            default:
                f07 f07Var = (f07) this.c;
                if (this.b) {
                    switch (message.what) {
                        case 1:
                            x27.E(message.getData());
                            String str = (String) message.obj;
                            return;
                        case 2:
                            f07Var.b((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            f07Var.a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            iu6 iu6Var = (iu6) message.obj;
                            return;
                        case 5:
                            List list = (List) message.obj;
                            return;
                        case 6:
                            CharSequence charSequence = (CharSequence) message.obj;
                            return;
                        case 7:
                            x27.E((Bundle) message.obj);
                            return;
                        case 8:
                            f07Var.d();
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

    public yc3(ad3 ad3Var, Looper looper) {
        super(looper);
        this.c = ad3Var;
    }
}
