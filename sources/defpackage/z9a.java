package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Canvas;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z9a extends d01 implements uv7, yt3, kc4 {
    public String A2;
    public int B2;
    public final x9a C2;
    public boolean D2;
    public final fo0 R1;
    public final int S1;
    public boolean T1;
    public final z9a U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final bj7 Y1;
    public final d8f Z1;
    public xa7 a2;
    public boolean b2;
    public boolean c2;
    public final FrameLayout d2;
    public final u22 e2;
    public final iu3 f2;
    public final z65 g2;
    public final cd0 h2;
    public o4f i2;
    public xa7 j2;
    public String k2;
    public int l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public String p2;
    public int q2;
    public final x9a r2;
    public String s2;
    public boolean t2;
    public boolean u2;
    public boolean v2;
    public qzc w2;
    public boolean x2;
    public boolean y2;
    public int z2;

    public z9a(Context context, boolean z, z9a z9aVar, d8f d8fVar, x73 x73Var) {
        super(2, (wie) x73Var, context, true);
        kn0 kn0Var;
        int M;
        h63 h63Var = h63.h;
        this.R1 = new fo0(0, this, h63Var, 380L, false);
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.q2 = -1;
        this.r2 = new Runnable(this) {
            public final z9a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        z9a z9aVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                query.getInt(0);
                                String string = query.getString(1);
                                String string2 = query.getString(2);
                                String string3 = query.getString(3);
                                int i2 = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(string3);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i;
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(z9aVar2.a).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = string3;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String F = og4.F(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = i2;
                                tL_documentAttributeAudio.title = string2;
                                tL_documentAttributeAudio.performer = string;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                arrayList.add(new xa7(z9aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        nm.h3(new or9(z9aVar2, arrayList, (byte) 28));
                        return;
                    case 1:
                        this.b.Y0();
                        return;
                    default:
                        this.b.X0();
                        return;
                }
            }
        };
        this.z2 = -1;
        this.B2 = -2000000000;
        this.C2 = new Runnable(this) {
            public final z9a b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        z9a z9aVar2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i = -2000000000;
                            while (query.moveToNext()) {
                                query.getInt(0);
                                String string = query.getString(1);
                                String string2 = query.getString(2);
                                String string3 = query.getString(3);
                                int i2 = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(string3);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i;
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(z9aVar2.a).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = string3;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String F = og4.F(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (F.length() <= 0) {
                                    F = "mp3";
                                }
                                sb.append(F);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = i2;
                                tL_documentAttributeAudio.title = string2;
                                tL_documentAttributeAudio.performer = string;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                arrayList.add(new xa7(z9aVar2.a, tL_message, false, true));
                                i--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                        }
                        nm.h3(new or9(z9aVar2, arrayList, (byte) 28));
                        return;
                    case 1:
                        this.b.Y0();
                        return;
                    default:
                        this.b.X0();
                        return;
                }
            }
        };
        this.t1 = 0.35f;
        D();
        P0();
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-20.0f);
        this.T1 = z;
        this.S1 = au3.q(this.a).k();
        this.U1 = z9aVar;
        this.Z1 = d8fVar;
        z65 d = this.Y0.d(new y9a(this));
        this.g2 = d;
        if (Build.VERSION.SDK_INT >= 31 && fna.f()) {
            iu3 iu3Var = new iu3(false);
            this.f2 = iu3Var;
            this.Y0.a(iu3Var);
            d75 d75Var = new d75(d);
            d75Var.f = d;
            d75Var.d = iu3Var;
            d75Var.e = -2;
            kn0Var = new kn0(d75Var, d75Var, d75Var);
            kn0Var.k = true;
            if (crh.e(262144)) {
                M = nm.M(8.0f);
            } else {
                M = nm.M(48.0f);
            }
            kn0Var.d = M;
            kn0Var.e = M;
            kn0Var.j = this.Y0;
        } else {
            this.f2 = null;
            kn0Var = new kn0(d, d, d);
        }
        this.h2 = new cd0(this, (byte) 11);
        int i = aje.U6;
        u22 u22Var = new u22(context, i, x73Var);
        this.e2 = u22Var;
        u22Var.setVisibility(4);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d2 = frameLayout;
        iv4 iv4Var = new iv4(context, x73Var);
        iv4Var.r.setOnFocusChangeListener(new cx3(this, (byte) 4));
        iv4Var.x = true;
        iv4Var.setPadding(nm.M(3.0f), nm.M(3.0f), nm.M(3.0f), nm.M(3.0f));
        iv4Var.updateColors();
        iv4Var.setPadding(nm.M(4.0f), nm.M(4.0f), nm.M(4.0f), nm.M(4.0f));
        iv4Var.r.addTextChangedListener(new h25(this, (byte) 20));
        iv4Var.r.setHint(ki6.M0(2131745398, null));
        frameLayout.addView(u22Var, nqh.g());
        frameLayout.addView(iv4Var, nqh.d(-1, 48.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f));
        iv4Var.setupBlurredBackground(kn0Var.c(iv4Var, ksg.o(x73Var), false));
        frameLayout.setPadding(nm.M(8.0f) + this.v0, 0, nm.M(8.0f) + this.v0, 0);
        this.b.addView(frameLayout, nqh.e(-1, -2, 55));
        q0(i);
        kf9 kf9Var = this.m1;
        int i2 = this.v0;
        kf9Var.setPadding(i2, 0, i2, 0);
        this.m1.z1();
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63Var);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        if (!z) {
            int i3 = this.a;
            bj7 bj7Var = new bj7(i3, b6f.h(i3).e());
            this.Y1 = bj7Var;
            bj7Var.b();
            Y0();
            X0();
        } else {
            this.Y1 = null;
            if (this.T1 && !this.D2) {
                this.D2 = true;
                Utilities.e.b(new Runnable(this) {
                    public final z9a b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        switch (r2) {
                            case 0:
                                z9a z9aVar2 = this.b;
                                String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                                ArrayList arrayList = new ArrayList();
                                try {
                                    Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                                    int i4 = -2000000000;
                                    while (query.moveToNext()) {
                                        query.getInt(0);
                                        String string = query.getString(1);
                                        String string2 = query.getString(2);
                                        String string3 = query.getString(3);
                                        int i22 = (int) (query.getLong(4) / 1000);
                                        query.getString(5);
                                        File file = new File(string3);
                                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                        tL_message.out = true;
                                        tL_message.id = i4;
                                        tL_message.peer_id = new TLObject();
                                        ?? tLObject = new TLObject();
                                        tL_message.from_id = tLObject;
                                        cic cicVar = tL_message.peer_id;
                                        long e = b6f.h(z9aVar2.a).e();
                                        tLObject.user_id = e;
                                        cicVar.user_id = e;
                                        tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                        tL_message.message = "";
                                        tL_message.attachPath = string3;
                                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                        tL_message.media = tL_messageMediaDocument;
                                        tL_messageMediaDocument.flags |= 3;
                                        tL_messageMediaDocument.document = new TLRPC.TL_document();
                                        tL_message.flags |= 768;
                                        String F = og4.F(file);
                                        TLRPC.Document document = tL_message.media.document;
                                        document.id = 0L;
                                        document.access_hash = 0L;
                                        document.file_reference = new byte[0];
                                        document.date = tL_message.date;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("audio/");
                                        if (F.length() <= 0) {
                                            F = "mp3";
                                        }
                                        sb.append(F);
                                        document.mime_type = sb.toString();
                                        tL_message.media.document.size = (int) file.length();
                                        tL_message.media.document.dc_id = 0;
                                        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                        tL_documentAttributeAudio.duration = i22;
                                        tL_documentAttributeAudio.title = string2;
                                        tL_documentAttributeAudio.performer = string;
                                        tL_documentAttributeAudio.flags |= 3;
                                        tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                        TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                        tL_documentAttributeFilename.file_name = file.getName();
                                        tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                        arrayList.add(new xa7(z9aVar2.a, tL_message, false, true));
                                        i4--;
                                    }
                                    query.close();
                                } catch (Exception e2) {
                                    tg4.g(e2, true);
                                }
                                nm.h3(new or9(z9aVar2, arrayList, (byte) 28));
                                return;
                            case 1:
                                this.b.Y0();
                                return;
                            default:
                                this.b.X0();
                                return;
                        }
                    }
                });
            }
        }
        this.m1.setOnScrollListener(new rc7(this, (byte) 21));
        this.m1.setOnItemClickListener(new us(this, d8fVar, x73Var, (byte) 4));
        this.Y0.b(this.m1);
        this.Y0.i(this.b);
        this.Y0.a = new y9a(this);
    }

    public static boolean Z0(String str, String str2, String str3) {
        if (str3 != null) {
            String lowerCase = str3.toLowerCase();
            if (!lowerCase.startsWith(str) && !g59.s(" ", str, lowerCase)) {
                String N3 = nm.N3(lowerCase);
                if (!N3.startsWith(str2) && !N3.contains(" ".concat(str2))) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, false, new w9a(this, (byte) 0), this.K0);
        this.i2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131744058, null);
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        int i2;
        if (i == 0) {
            u22 u22Var = this.e2;
            u22Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            u22Var.setVisibility(i2);
        }
    }

    @Override
    public final void N0(Canvas canvas, View view) {
        a1();
        super.N0(canvas, view);
    }

    @Override
    public final void T(String str) {
        xa7 xa7Var = this.a2;
        if (xa7Var != null && TextUtils.equals(xa7Var.W0(), str)) {
            this.Z1.a(this.a2);
            z9a z9aVar = this.U1;
            if (z9aVar != null) {
                z9aVar.dismiss();
            }
            dismiss();
        }
    }

    public final int U0(boolean z, ArrayList arrayList, String str, ArrayList arrayList2, boolean z2, boolean z3, int i) {
        String lowerCase;
        int i2;
        int i3 = 0;
        if (arrayList2 != null && (!arrayList2.isEmpty() || z2)) {
            ArrayList arrayList3 = new ArrayList();
            String str2 = this.k2;
            if (str2 == null) {
                lowerCase = null;
            } else {
                lowerCase = str2.toLowerCase();
            }
            String N3 = nm.N3(lowerCase);
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                xa7 xa7Var = (xa7) obj;
                if (!z) {
                    xa7Var.Z5(this.k2, true);
                    arrayList3.add(xa7Var);
                } else if (!TextUtils.isEmpty(lowerCase) && arrayList2 != this.W1) {
                    String D1 = xa7Var.D1(true);
                    String B1 = xa7Var.B1(true);
                    if (Z0(lowerCase, N3, D1) || Z0(lowerCase, N3, B1)) {
                        xa7Var.Z5(this.k2, true);
                        arrayList3.add(xa7Var);
                    }
                } else {
                    xa7Var.Z5(null, true);
                    arrayList3.add(xa7Var);
                }
            }
            if (!arrayList3.isEmpty() || z2) {
                if (!arrayList.isEmpty() && arrayList.size() > 1) {
                    arrayList.add(d3f.E(null));
                    i2 = nm.M(12.0f);
                } else {
                    i2 = 0;
                }
                this.i2.V();
                arrayList.add(d3f.v(str));
                int size2 = arrayList3.size();
                while (i3 < size2) {
                    Object obj2 = arrayList3.get(i3);
                    i3++;
                    x22 x22Var = new x22(this, (byte) 9);
                    int i5 = cna.b;
                    d3f M = d3f.M(cna.class);
                    M.H = (xa7) obj2;
                    M.I = x22Var;
                    arrayList.add(M);
                    i2 += nm.M(56.0f);
                }
                if (z2) {
                    arrayList.add(d3f.p(4));
                    arrayList.add(d3f.p(4));
                    arrayList.add(d3f.p(4));
                    i2 += nm.M(56.0f) * 3;
                }
                if (z3 && !z2) {
                    d3f c = d3f.c(i, 2131230875, ki6.M0(2131744895, null));
                    c.r = true;
                    arrayList.add(c);
                    i2 += nm.M(50.0f);
                }
                this.i2.U();
                return i2;
            }
        }
        return 0;
    }

    public final void V0() {
        if (this.z2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.z2, true);
        }
        this.z2 = -1;
        this.s2 = "";
        this.t2 = false;
        this.X1.clear();
        this.u2 = false;
        this.v2 = false;
    }

    public final void W0() {
        if (this.q2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.q2, true);
        }
        this.q2 = -1;
        this.l2 = 0;
        this.W1.clear();
        this.n2 = false;
        this.o2 = false;
    }

    public final void X0() {
        String str = (String) gj7.w1(this.a).r4.W.g;
        if (!TextUtils.isEmpty(str)) {
            String str2 = this.A2;
            String str3 = this.k2;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            if (!TextUtils.equals(str2, str3)) {
                V0();
            }
            if (!this.u2 && !TextUtils.isEmpty(this.k2) && this.k2.length() >= 3) {
                if (this.X1.isEmpty() || this.t2) {
                    qzc qzcVar = this.w2;
                    if (qzcVar == null) {
                        TLObject g2 = gj7.w1(this.a).g2(str);
                        if (g2 instanceof qzc) {
                            qzcVar = (qzc) g2;
                        } else {
                            qzcVar = null;
                        }
                        this.w2 = qzcVar;
                    }
                    if (qzcVar == null) {
                        if (!this.x2 && !this.y2) {
                            this.x2 = true;
                            gj7.w1(this.a).e2().a(str, null, new mo9(this, (byte) 4));
                            return;
                        }
                        return;
                    }
                    this.u2 = true;
                    qzc f = b6f.h(this.a).f();
                    ?? tLMethod = new TLMethod();
                    tLMethod.bot = gj7.w1(this.a).u1(this.w2);
                    tLMethod.peer = gj7.q1(f);
                    tLMethod.offset = (this.X1.isEmpty() || (r0 = this.s2) == null) ? "" : "";
                    String str5 = this.k2;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    this.A2 = str4;
                    tLMethod.query = str4;
                    this.z2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new w9a(this, (byte) 1));
                    this.i2.O(true);
                }
            }
        }
    }

    public final void Y0() {
        if (!this.T1) {
            String str = this.p2;
            String str2 = this.k2;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            if (!TextUtils.equals(str, str2)) {
                W0();
            }
            if (!this.n2) {
                ArrayList arrayList = this.W1;
                if (!arrayList.isEmpty() && !this.m2) {
                    return;
                }
                this.n2 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.filter = new TLObject();
                String str4 = this.k2;
                if (str4 != null) {
                    str3 = str4;
                }
                this.p2 = str3;
                tLMethod.q = str3;
                tLMethod.limit = 20;
                if (arrayList.size() > 0) {
                    xa7 xa7Var = (xa7) h50.g(1, arrayList);
                    tLMethod.offset_id = xa7Var.j1();
                    tLMethod.offset_rate = this.l2;
                    tLMethod.offset_peer = gj7.w1(this.a).n1(xa7.G1(xa7Var.k.peer_id));
                } else {
                    tLMethod.offset_rate = 0;
                    tLMethod.offset_id = 0;
                    tLMethod.offset_peer = new TLObject();
                }
                this.q2 = ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new wj5(this, (byte) 29));
                this.i2.O(true);
            }
        }
    }

    public final void a1() {
        float f = nm.q.y;
        boolean z = false;
        int i = 0;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i >= kf9Var.getChildCount()) {
                break;
            }
            View childAt = kf9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        this.d2.setTranslationY(Math.max(org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m, f));
        if (f <= org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + nm.m) {
            z = true;
        }
        this.R1.a(z, true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.a4) {
            this.i2.O(true);
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.j2 != null && MediaController.x().H(this.j2)) {
            MediaController.x().l(true, true, false, false);
        }
        this.j2 = null;
    }

    @Override
    public final int getObserverTag() {
        return this.S1;
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            z65 z65Var = this.g2;
            if (z65Var != null) {
                z65Var.a(aje.u0(aje.X5, this.K0));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.a).b(this, yv7.a4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.a).n(this, yv7.a4);
    }

    @Override
    public final void H(boolean z) {
    }

    @Override
    public final void a0(float f, int i) {
    }

    @Override
    public final void j(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
