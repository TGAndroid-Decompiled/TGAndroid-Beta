package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Timer;
public final class yc9 extends v7d {
    public boolean b;
    public t7d c;
    public final ArrayList d;
    public final ee8 e;
    public final Object f;
    public Timer h;
    public gz3 n;
    public short r;
    public boolean s;

    public yc9(p7d p7dVar) {
        super("ReadingThread", p7dVar, 1);
        this.d = new ArrayList();
        this.f = new Object();
        this.e = p7dVar.u;
    }

    @Override
    public final void a() {
        try {
            g();
        } catch (Throwable th) {
            q7d q7dVar = new q7d(38, "An uncaught throwable was detected in the reading thread: " + th.getMessage(), th);
            hl4 hl4Var = this.a.d;
            hl4Var.d(q7dVar);
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    e95Var.getClass();
                }
            }
        }
        p7d p7dVar = this.a;
        t7d t7dVar = this.c;
        synchronized (p7dVar.g) {
            p7dVar.q = true;
            p7dVar.s = t7dVar;
            if (p7dVar.r) {
                p7dVar.d();
            }
        }
    }

    public final void b() {
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            e95 e95Var = (e95) obj;
            try {
                try {
                    e95Var.getClass();
                } catch (Throwable unused) {
                    e95Var.getClass();
                }
            } catch (Throwable unused2) {
            }
        }
    }

    public final void c(byte[] bArr) {
        p7d p7dVar = this.a;
        p7dVar.getClass();
        hl4 hl4Var = p7dVar.d;
        int i = 0;
        try {
            SecureRandom secureRandom = xl7.a;
            String str = null;
            if (bArr != null) {
                try {
                    str = new String(bArr, 0, bArr.length, "UTF-8");
                } catch (UnsupportedEncodingException | IndexOutOfBoundsException unused) {
                }
            }
            ArrayList arrayList = (ArrayList) hl4Var.u();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.b((p7d) hl4Var.b, str);
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable unused3) {
                    e95Var.getClass();
                }
            }
        } catch (Throwable th) {
            p7dVar.d.d(new q7d(37, "Failed to convert payload data into a string: " + th.getMessage(), th));
            ArrayList arrayList2 = (ArrayList) hl4Var.u();
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                e95 e95Var2 = (e95) obj2;
                try {
                    try {
                        e95Var2.getClass();
                    } catch (Throwable unused4) {
                    }
                } catch (Throwable unused5) {
                    e95Var2.getClass();
                }
            }
        }
    }

    public final void d() {
        synchronized (this.f) {
            Timer timer = this.h;
            if (timer != null) {
                timer.cancel();
                this.h = null;
            }
            gz3 gz3Var = this.n;
            if (gz3Var != null) {
                gz3Var.cancel();
                this.n = null;
            }
        }
    }

    public final byte[] e(byte[] bArr) {
        try {
            return this.e.c(bArr);
        } catch (q7d e) {
            p7d p7dVar = this.a;
            p7dVar.d.d(e);
            ArrayList arrayList = (ArrayList) p7dVar.d.u();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                e95 e95Var = (e95) obj;
                try {
                    try {
                        e95Var.getClass();
                    } catch (Throwable unused) {
                        e95Var.getClass();
                    }
                } catch (Throwable unused2) {
                }
            }
            p7dVar.g(t7d.a(1003, e.getMessage()));
            return null;
        }
    }

    public final boolean f(t7d t7dVar) {
        byte[] bArr;
        ArrayList arrayList = (ArrayList) this.a.d.u();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            e95 e95Var = (e95) obj;
            try {
                try {
                    e95Var.getClass();
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                e95Var.getClass();
            }
        }
        int i3 = t7dVar.e;
        boolean z = true;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    switch (i3) {
                        case 8:
                            k89 k89Var = this.a.b;
                            this.c = t7dVar;
                            synchronized (k89Var) {
                                int i4 = k89Var.b;
                                if (i4 != 4 && i4 != 5) {
                                    k89Var.b = 4;
                                    if (k89Var.c == 1) {
                                        k89Var.c = 2;
                                    }
                                    this.a.g(t7dVar);
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                this.a.d.f();
                            }
                            ArrayList arrayList2 = (ArrayList) this.a.d.u();
                            int size2 = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size2) {
                                Object obj2 = arrayList2.get(i5);
                                i5++;
                                e95 e95Var2 = (e95) obj2;
                                try {
                                    try {
                                        e95Var2.getClass();
                                    } catch (Throwable unused3) {
                                        e95Var2.getClass();
                                    }
                                } catch (Throwable unused4) {
                                }
                            }
                            return false;
                        case 9:
                            p7d p7dVar = this.a;
                            ArrayList arrayList3 = (ArrayList) p7dVar.d.u();
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                Object obj3 = arrayList3.get(i);
                                i++;
                                e95 e95Var3 = (e95) obj3;
                                try {
                                    try {
                                        e95Var3.getClass();
                                    } catch (Throwable unused5) {
                                        e95Var3.getClass();
                                    }
                                } catch (Throwable unused6) {
                                }
                            }
                            byte[] bArr2 = t7dVar.g;
                            ?? obj4 = new Object();
                            obj4.a = true;
                            obj4.e = 10;
                            obj4.c(bArr2);
                            p7dVar.g(obj4);
                            return true;
                        case 10:
                            ArrayList arrayList4 = (ArrayList) this.a.d.u();
                            int size4 = arrayList4.size();
                            while (i < size4) {
                                Object obj5 = arrayList4.get(i);
                                i++;
                                e95 e95Var4 = (e95) obj5;
                                try {
                                    try {
                                        e95Var4.getClass();
                                    } catch (Throwable unused7) {
                                        e95Var4.getClass();
                                    }
                                } catch (Throwable unused8) {
                                }
                            }
                            break;
                    }
                } else {
                    ArrayList arrayList5 = (ArrayList) this.a.d.u();
                    int size5 = arrayList5.size();
                    while (i < size5) {
                        Object obj6 = arrayList5.get(i);
                        i++;
                        e95 e95Var5 = (e95) obj6;
                        try {
                            try {
                                e95Var5.getClass();
                            } catch (Throwable unused9) {
                            }
                        } catch (Throwable unused10) {
                            e95Var5.getClass();
                        }
                    }
                    if (!t7dVar.a) {
                        this.d.add(t7dVar);
                    } else {
                        byte[] bArr3 = t7dVar.g;
                        if (this.e != null && t7dVar.b) {
                            e(bArr3);
                        }
                        b();
                    }
                }
            } else {
                ArrayList arrayList6 = (ArrayList) this.a.d.u();
                int size6 = arrayList6.size();
                while (i < size6) {
                    Object obj7 = arrayList6.get(i);
                    i++;
                    e95 e95Var6 = (e95) obj7;
                    try {
                        try {
                            e95Var6.getClass();
                        } catch (Throwable unused11) {
                            e95Var6.getClass();
                        }
                    } catch (Throwable unused12) {
                    }
                }
                if (!t7dVar.a) {
                    this.d.add(t7dVar);
                } else {
                    byte[] bArr4 = t7dVar.g;
                    if (this.e != null && t7dVar.b) {
                        bArr4 = e(bArr4);
                    }
                    c(bArr4);
                }
            }
            return true;
        }
        ArrayList arrayList7 = this.d;
        p7d p7dVar2 = this.a;
        ArrayList arrayList8 = (ArrayList) p7dVar2.d.u();
        int size7 = arrayList8.size();
        int i6 = 0;
        while (i6 < size7) {
            Object obj8 = arrayList8.get(i6);
            i6++;
            e95 e95Var7 = (e95) obj8;
            try {
                try {
                    e95Var7.getClass();
                } catch (Throwable unused13) {
                    e95Var7.getClass();
                }
            } catch (Throwable unused14) {
            }
        }
        arrayList7.add(t7dVar);
        if (t7dVar.a) {
            byte[] bArr5 = null;
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                int size8 = arrayList7.size();
                int i7 = 0;
                while (i7 < size8) {
                    Object obj9 = arrayList7.get(i7);
                    i7++;
                    byte[] bArr6 = ((t7d) obj9).g;
                    if (bArr6 != null && bArr6.length != 0) {
                        byteArrayOutputStream.write(bArr6);
                    }
                }
                bArr = byteArrayOutputStream.toByteArray();
            } catch (IOException | OutOfMemoryError e) {
                q7d q7dVar = new q7d(36, "Failed to concatenate payloads of multiple frames to construct a message: " + e.getMessage(), e);
                this.a.d.d(q7dVar);
                ArrayList arrayList9 = (ArrayList) p7dVar2.d.u();
                int size9 = arrayList9.size();
                int i8 = 0;
                while (i8 < size9) {
                    Object obj10 = arrayList9.get(i8);
                    i8++;
                    e95 e95Var8 = (e95) obj10;
                    try {
                        try {
                            e95Var8.getClass();
                        } catch (Throwable unused15) {
                        }
                    } catch (Throwable unused16) {
                        e95Var8.getClass();
                    }
                }
                p7dVar2.g(t7d.a(1009, q7dVar.getMessage()));
                bArr = null;
            }
            if (bArr != null) {
                if (this.e != null && ((t7d) arrayList7.get(0)).b) {
                    bArr5 = e(bArr);
                } else {
                    bArr5 = bArr;
                }
            }
            if (bArr5 == null) {
                return false;
            }
            if (((t7d) arrayList7.get(0)).e == 1) {
                c(bArr5);
            } else {
                b();
            }
            arrayList7.clear();
        }
        return true;
    }

    public final void g() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc9.g():void");
    }

    public final void h() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            interrupt();
            this.r = (short) 10000;
            i();
        }
    }

    public final void i() {
        synchronized (this.f) {
            Timer timer = this.h;
            if (timer != null) {
                timer.cancel();
                this.h = null;
            }
            gz3 gz3Var = this.n;
            if (gz3Var != null) {
                gz3Var.cancel();
                this.n = null;
            }
            this.n = new gz3(this, (byte) 3);
            Timer timer2 = new Timer("ReadingThreadCloseTimer");
            this.h = timer2;
            timer2.schedule(this.n, this.r);
        }
    }

    public final void j(t7d t7dVar) {
        byte[] bArr;
        int i;
        this.a.getClass();
        boolean z = true;
        if ((this.e != null && ((i = t7dVar.e) == 1 || i == 2)) || !t7dVar.b) {
            if (!t7dVar.c) {
                if (!t7dVar.d) {
                    int i2 = t7dVar.e;
                    if (i2 != 0 && i2 != 1 && i2 != 2) {
                        switch (i2) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                String hexString = Integer.toHexString(t7dVar.e);
                                throw new q7d(31, "A frame has an unknown opcode: 0x" + hexString);
                        }
                    }
                    if (!t7dVar.f) {
                        if (8 <= i2 && i2 <= 15) {
                            if (!t7dVar.a) {
                                throw new q7d(32, "A control frame is fragmented.");
                            }
                        } else {
                            if (this.d.size() == 0) {
                                z = false;
                            }
                            i2 = t7dVar.e;
                            if (i2 == 0) {
                                if (!z) {
                                    throw new q7d(33, "A continuation frame was detected although a continuation had not started.");
                                }
                            } else if (z) {
                                throw new q7d(34, "A non-control frame was detected although the existing continuation had not been closed.");
                            }
                        }
                        if (8 > i2 || i2 > 15 || (bArr = t7dVar.g) == null || 125 >= bArr.length) {
                            return;
                        }
                        int length = bArr.length;
                        throw new q7d(35, "The payload size of a control frame exceeds the maximum size (125 bytes): " + length);
                    }
                    throw new q7d(30, "A frame from the server is masked.");
                }
                throw new q7d(29, "The RSV3 bit of a frame is set unexpectedly.");
            }
            throw new q7d(29, "The RSV2 bit of a frame is set unexpectedly.");
        }
        throw new q7d(29, "The RSV1 bit of a frame is set unexpectedly.");
    }
}
