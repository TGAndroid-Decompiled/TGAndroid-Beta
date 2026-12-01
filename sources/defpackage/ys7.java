package defpackage;

import android.media.SoundPool;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class ys7 implements Runnable {
    public final byte a;
    public final lt7 b;

    public ys7(lt7 lt7Var, byte b) {
        this.a = b;
        this.b = lt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lt7 lt7Var = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = lt7Var.a;
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    z77 z77Var = (z77) arrayList.get(i);
                    long B0 = z77.B0(z77Var.k);
                    TLRPC.Message message = z77Var.k;
                    if ((!message.mentioned || !(message.action instanceof TLRPC.TL_messageActionPinMessage)) && !bh3.B(B0) && (z77Var.k.peer_id.channel_id == 0 || z77Var.z4())) {
                        arrayList2.add(0, z77Var);
                    }
                }
                if (!arrayList2.isEmpty() && !gl.o2(false) && !sja.B) {
                    gl.d3(new at7(lt7Var, arrayList2, (byte) 0));
                    return;
                }
                return;
            case 1:
                int i2 = Calendar.getInstance().get(11);
                if (i2 >= 11 && i2 <= 22) {
                    lt7.m0.b(lt7Var.e0, null);
                    lt7Var.Z(true);
                    return;
                }
                lt7Var.R();
                return;
            case 2:
                lt7Var.z();
                return;
            case 3:
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - lt7Var.X) > 100) {
                        lt7Var.X = SystemClock.elapsedRealtime();
                        if (lt7Var.Y == null) {
                            SoundPool soundPool = new SoundPool(3, 1, 0);
                            lt7Var.Y = soundPool;
                            soundPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                                @Override
                                public final void onLoadComplete(SoundPool soundPool2, int i3, int i4) {
                                    switch (r1) {
                                        case 0:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e) {
                                                    zd4.g(e, true);
                                                    return;
                                                }
                                            }
                                            return;
                                        default:
                                            if (i4 == 0) {
                                                try {
                                                    soundPool2.play(i3, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e2) {
                                                    zd4.g(e2, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i3 = lt7Var.a0;
                        if (i3 == 0 && !lt7Var.c0) {
                            lt7Var.c0 = true;
                            i3 = lt7Var.Y.load(a.b, 2131624200, 1);
                            lt7Var.a0 = i3;
                        }
                        int i4 = i3;
                        if (i4 != 0) {
                            try {
                                lt7Var.Y.play(i4, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e) {
                                zd4.g(e, true);
                                return;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 4:
                lt7Var.Z(false);
                return;
            case 5:
                lt7Var.getClass();
                if (Math.abs(SystemClock.elapsedRealtime()) > 500) {
                    try {
                        if (lt7Var.Y == null) {
                            SoundPool soundPool2 = new SoundPool(3, 1, 0);
                            lt7Var.Y = soundPool2;
                            soundPool2.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                                @Override
                                public final void onLoadComplete(SoundPool soundPool22, int i32, int i42) {
                                    switch (r1) {
                                        case 0:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e3) {
                                                    zd4.g(e3, true);
                                                    return;
                                                }
                                            }
                                            return;
                                        default:
                                            if (i42 == 0) {
                                                try {
                                                    soundPool22.play(i32, 1.0f, 1.0f, 1, 0, 1.0f);
                                                    return;
                                                } catch (Exception e22) {
                                                    zd4.g(e22, true);
                                                    return;
                                                }
                                            }
                                            return;
                                    }
                                }
                            });
                        }
                        int i5 = lt7Var.Z;
                        if (i5 == 0 && !lt7Var.b0) {
                            lt7Var.b0 = true;
                            i5 = lt7Var.Y.load(a.b, 2131624197, 1);
                            lt7Var.Z = i5;
                        }
                        int i6 = i5;
                        if (i6 != 0) {
                            try {
                                lt7Var.Y.play(i6, 1.0f, 1.0f, 1, 0, 1.0f);
                                return;
                            } catch (Exception e3) {
                                zd4.g(e3, true);
                                return;
                            }
                        }
                        return;
                    } catch (Exception e4) {
                        zd4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                fl6 fl6Var = lt7Var.c;
                ArrayList arrayList3 = lt7Var.a;
                int i7 = 0;
                boolean z = false;
                while (i7 < arrayList3.size()) {
                    z77 z77Var2 = (z77) arrayList3.get(i7);
                    if (z77Var2 != null && z77Var2.J) {
                        arrayList3.remove(i7);
                        i7--;
                        SparseArray sparseArray = (SparseArray) fl6Var.f(z77.B0(z77Var2.k));
                        if (sparseArray != null) {
                            sparseArray.remove(z77Var2.e1());
                            if (sparseArray.size() <= 0) {
                                fl6Var.l(z77.B0(z77Var2.k));
                            }
                        }
                        z = true;
                    }
                    i7++;
                }
                ui7 messagesStorage = lt7Var.getMessagesStorage();
                messagesStorage.a.c(new rg7(messagesStorage, (byte) 16));
                if (z) {
                    lt7Var.Z(false);
                    return;
                }
                return;
            case 7:
                lt7Var.A();
                return;
            case 8:
                ArrayList arrayList4 = lt7Var.E;
                boolean isEmpty = arrayList4.isEmpty();
                arrayList4.clear();
                lt7Var.F.b();
                ui7 messagesStorage2 = lt7Var.getMessagesStorage();
                messagesStorage2.a.c(new rg7(messagesStorage2, (byte) 15));
                if (!isEmpty) {
                    lt7Var.Z(false);
                    return;
                }
                return;
            case 9:
                fl6 fl6Var2 = lt7Var.h;
                lt7.m0.b(lt7Var.e0, null);
                lt7Var.n.b();
                for (int i8 = 0; i8 < fl6Var2.m(); i8++) {
                    lt7.m0.b(((Integer) fl6Var2.n(i8)).intValue(), null);
                }
                fl6Var2.b();
                return;
            case 10:
                lt7Var.S(lt7Var.t());
                return;
            case 11:
                ArrayList arrayList5 = lt7Var.E;
                long currentTimeMillis = System.currentTimeMillis();
                int i9 = 0;
                boolean z2 = false;
                while (i9 < arrayList5.size()) {
                    kt7 kt7Var = (kt7) arrayList5.get(i9);
                    Iterator it = kt7Var.c.entrySet().iterator();
                    while (it.hasNext()) {
                        if (currentTimeMillis >= ((Long) ((Pair) ((Map.Entry) it.next()).getValue()).second).longValue()) {
                            it.remove();
                            z2 = true;
                        }
                    }
                    if (z2) {
                        if (kt7Var.c.isEmpty()) {
                            ui7 messagesStorage3 = lt7Var.getMessagesStorage();
                            messagesStorage3.a.c(new wh7(messagesStorage3, kt7Var.a, (byte) 2));
                            arrayList5.remove(i9);
                            i9--;
                        } else {
                            ui7 messagesStorage4 = lt7Var.getMessagesStorage();
                            messagesStorage4.a.c(new dc7(messagesStorage4, kt7Var, (byte) 24));
                        }
                    }
                    i9++;
                }
                if (z2) {
                    lt7Var.Z(false);
                }
                lt7Var.d0();
                return;
            case 12:
                PowerManager.WakeLock wakeLock = lt7Var.W;
                ArrayList arrayList6 = lt7Var.b;
                if (r11.a) {
                    zd4.b("delay reached");
                }
                if (!arrayList6.isEmpty()) {
                    lt7Var.Z(true);
                    arrayList6.clear();
                }
                try {
                    if (wakeLock.isHeld()) {
                        wakeLock.release();
                        return;
                    }
                    return;
                } catch (Exception e5) {
                    zd4.g(e5, true);
                    return;
                }
            default:
                lt7Var.getNotificationCenter().a(lt7Var, 143);
                return;
        }
    }
}
