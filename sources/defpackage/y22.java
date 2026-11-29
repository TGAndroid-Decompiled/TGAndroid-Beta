package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class y22 extends g22 implements kp7, v94 {
    public String E;
    public int F;
    public boolean G;
    public boolean H;
    public ArrayList I;
    public final HashSet J;
    public final te7 K;
    public final ArrayList L;
    public final ArrayList M;
    public final ArrayList N;
    public v22 O;
    public s67 P;
    public final boolean Q;
    public final byte R;
    public final byte S;
    public final p22 T;
    public int U;
    public int V;
    public String W;
    public boolean a0;
    public final p22 b0;
    public int c0;
    public boolean d0;
    public int e0;
    public String f0;
    public final p22 g0;
    public boolean h0;
    public TLRPC.User i0;
    public boolean j0;
    public boolean k0;
    public String l0;
    public int m0;
    public final fn0 n;
    public boolean n0;
    public final FrameLayout r;
    public final k22 s;
    public final wa w;
    public final n22 x;
    public final el3 y;

    public y22(o22 o22Var, wqb wqbVar, Context context) {
        super(o22Var, wqbVar, context);
        FrameLayout frameLayout;
        this.n = new fn0(0, this, r53.h, 380L, false);
        this.F = -1;
        this.I = new ArrayList();
        this.J = new HashSet();
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new ArrayList();
        this.Q = true;
        this.R = (byte) 2;
        this.S = (byte) 3;
        this.T = new Runnable(this) {
            public final y22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        y22 y22Var = this.b;
                        y22Var.O();
                        y22Var.b.I1(y22Var, 0);
                        return;
                    default:
                        y22 y22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(y22Var2.b.G3).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String D = ad4.D(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (D.length() <= 0) {
                                    D = "mp3";
                                }
                                sb.append(D);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new s67(y22Var2.b.G3, tL_message, false, true);
                                g10 a = g10.a(file);
                                if (a != null && a.o != null) {
                                    int L = hm.L(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= L && bitmap.getHeight() <= L) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = L;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                        }
                        hm.c3(new zy1(y22Var2, arrayList, (byte) 10));
                        return;
                }
            }
        };
        this.V = -1;
        this.b0 = new Runnable(this) {
            public final y22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        y22 y22Var = this.b;
                        y22Var.O();
                        y22Var.b.I1(y22Var, 0);
                        return;
                    default:
                        y22 y22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(y22Var2.b.G3).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String D = ad4.D(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (D.length() <= 0) {
                                    D = "mp3";
                                }
                                sb.append(D);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new s67(y22Var2.b.G3, tL_message, false, true);
                                g10 a = g10.a(file);
                                if (a != null && a.o != null) {
                                    int L = hm.L(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= L && bitmap.getHeight() <= L) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = L;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                        }
                        hm.c3(new zy1(y22Var2, arrayList, (byte) 10));
                        return;
                }
            }
        };
        this.e0 = -1;
        this.g0 = new Runnable(this) {
            public final y22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        y22 y22Var = this.b;
                        y22Var.O();
                        y22Var.b.I1(y22Var, 0);
                        return;
                    default:
                        y22 y22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(y22Var2.b.G3).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String D = ad4.D(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (D.length() <= 0) {
                                    D = "mp3";
                                }
                                sb.append(D);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new s67(y22Var2.b.G3, tL_message, false, true);
                                g10 a = g10.a(file);
                                if (a != null && a.o != null) {
                                    int L = hm.L(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= L && bitmap.getHeight() <= L) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = L;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                        }
                        hm.c3(new zy1(y22Var2, arrayList, (byte) 10));
                        return;
                }
            }
        };
        this.m0 = -1000000000;
        op7.f(this.b.G3).b(this, op7.f2);
        op7.f(this.b.G3).b(this, op7.h2);
        op7.f(this.b.G3).b(this, op7.g2);
        op7.f(this.b.G3).b(this, op7.V3);
        this.H = true;
        Utilities.e.c(new Runnable(this) {
            public final y22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        y22 y22Var = this.b;
                        y22Var.O();
                        y22Var.b.I1(y22Var, 0);
                        return;
                    default:
                        y22 y22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(y22Var2.b.G3).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String D = ad4.D(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (D.length() <= 0) {
                                    D = "mp3";
                                }
                                sb.append(D);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new s67(y22Var2.b.G3, tL_message, false, true);
                                g10 a = g10.a(file);
                                if (a != null && a.o != null) {
                                    int L = hm.L(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= L && bitmap.getHeight() <= L) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = L;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                        }
                        hm.c3(new zy1(y22Var2, arrayList, (byte) 10));
                        return;
                }
            }
        });
        n22 n22Var = new n22(brb.d6, wqbVar, context);
        this.x = n22Var;
        n22Var.setVisibility(4);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        k22 k22Var = new k22(this.b, wqbVar, context);
        this.s = k22Var;
        k22Var.setPadding(hm.L(4.0f), hm.L(4.0f), hm.L(4.0f), hm.L(4.0f));
        k22Var.r.addTextChangedListener(new b7(this, (byte) 8));
        k22Var.r.setHint(nd6.M0(2131745436, null));
        frameLayout2.addView(n22Var, dve.g());
        FrameLayout.LayoutParams d = dve.d(-1, 48.0f, 51, 7.0f, 8.0f, 7.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d).topMargin += hm.m;
        frameLayout2.addView(k22Var, d);
        ?? el3Var = new el3(context);
        this.y = el3Var;
        el3Var.setPadding(hm.L(11.0f), hm.L(21.0f), hm.L(11.0f), hm.L(21.0f));
        el3Var.setOnAnimatedHeightChangedListener(new Runnable(this) {
            public final y22 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                switch (r2) {
                    case 0:
                        wa waVar = this.b.w;
                        int i = -1;
                        boolean canScrollVertically = waVar.canScrollVertically(-1);
                        int i2 = -1;
                        int i3 = 0;
                        while (true) {
                            if (i3 < waVar.getChildCount()) {
                                View childAt = waVar.getChildAt(i3);
                                int S = RecyclerView.S(childAt);
                                int top = childAt.getTop();
                                if (S >= 0) {
                                    i2 = top;
                                    i = S;
                                } else {
                                    i3++;
                                    i2 = top;
                                    i = S;
                                }
                            }
                        }
                        waVar.g3.O(true);
                        if (!canScrollVertically) {
                            waVar.f3.g1(0, 0);
                            return;
                        } else if (i >= 0) {
                            waVar.f3.g1(i, i2 - waVar.getPaddingTop());
                            return;
                        } else {
                            return;
                        }
                    case 1:
                        this.b.Q();
                        return;
                    case 2:
                        this.b.R();
                        return;
                    case 3:
                        y22 y22Var = this.b;
                        y22Var.O();
                        y22Var.b.I1(y22Var, 0);
                        return;
                    default:
                        y22 y22Var2 = this.b;
                        String[] strArr = {"_id", "artist", "title", "_data", "duration", "album"};
                        ArrayList arrayList = new ArrayList();
                        try {
                            Cursor query = a.b.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, strArr, "is_music != 0", null, "title");
                            int i4 = -2000000000;
                            while (query.moveToNext()) {
                                ?? obj = new Object();
                                query.getInt(0);
                                obj.a = query.getString(1);
                                obj.b = query.getString(2);
                                obj.d = query.getString(3);
                                obj.c = (int) (query.getLong(4) / 1000);
                                query.getString(5);
                                File file = new File(obj.d);
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.id = i4;
                                tL_message.peer_id = new TLRPC.TL_peerUser();
                                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                                tL_message.from_id = tL_peerUser;
                                TLRPC.Peer peer = tL_message.peer_id;
                                long e = aec.h(y22Var2.b.G3).e();
                                tL_peerUser.user_id = e;
                                peer.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                tL_message.attachPath = obj.d;
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = new TLRPC.TL_document();
                                tL_message.flags |= 768;
                                String D = ad4.D(file);
                                TLRPC.Document document = tL_message.media.document;
                                document.id = 0L;
                                document.access_hash = 0L;
                                document.file_reference = new byte[0];
                                document.date = tL_message.date;
                                StringBuilder sb = new StringBuilder();
                                sb.append("audio/");
                                if (D.length() <= 0) {
                                    D = "mp3";
                                }
                                sb.append(D);
                                document.mime_type = sb.toString();
                                tL_message.media.document.size = (int) file.length();
                                tL_message.media.document.dc_id = 0;
                                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                                tL_documentAttributeAudio.duration = obj.c;
                                tL_documentAttributeAudio.title = obj.b;
                                tL_documentAttributeAudio.performer = obj.a;
                                tL_documentAttributeAudio.flags |= 3;
                                tL_message.media.document.attributes.add(tL_documentAttributeAudio);
                                TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
                                tL_documentAttributeFilename.file_name = file.getName();
                                tL_message.media.document.attributes.add(tL_documentAttributeFilename);
                                obj.e = new s67(y22Var2.b.G3, tL_message, false, true);
                                g10 a = g10.a(file);
                                if (a != null && a.o != null) {
                                    int L = hm.L(44.0f);
                                    Bitmap bitmap = a.o;
                                    if (bitmap.getWidth() <= L && bitmap.getHeight() <= L) {
                                        obj.e.J1 = bitmap;
                                    } else {
                                        float f = L;
                                        float min = Math.min(f / bitmap.getWidth(), f / bitmap.getHeight());
                                        obj.e.J1 = Bitmap.createScaledBitmap(bitmap, (int) (bitmap.getWidth() * min), (int) (bitmap.getHeight() * min), true);
                                    }
                                }
                                arrayList.add(obj);
                                i4--;
                            }
                            query.close();
                        } catch (Exception e2) {
                            fd4.g(e2, true);
                        }
                        hm.c3(new zy1(y22Var2, arrayList, (byte) 10));
                        return;
                }
            }
        });
        if (o22Var.Z1 != null) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            el3Var.addView(frameLayout3);
            el3Var.j(frameLayout3, true, false);
            u22 u22Var = new u22(this, context, o22Var.Z1, frameLayout2, wqbVar, frameLayout3);
            frameLayout = frameLayout2;
            frameLayout3.addView(u22Var);
            el3Var.setCallFragmentContextView(u22Var);
        } else {
            frameLayout = frameLayout2;
        }
        FrameLayout.LayoutParams d2 = dve.d(-1, -2.0f, 51, 0.0f, 8.0f, 0.0f, 4.0f);
        ((ViewGroup.MarginLayoutParams) d2).topMargin = mk9.w(27.0f, hm.m, ((ViewGroup.MarginLayoutParams) d2).topMargin);
        frameLayout.addView(el3Var, d2);
        wa waVar = new wa((y22) this, context, o22Var.G3, new c(this, (byte) 27), new s22(this), new s22(this), wqbVar);
        this.w = waVar;
        waVar.g3.r = false;
        waVar.t1();
        setBlur3Capture(waVar);
        this.d = waVar;
        this.h = true;
        this.f = true;
        waVar.setClipToPadding(false);
        waVar.setHorizontalScrollBarEnabled(false);
        waVar.setVerticalScrollBarEnabled(false);
        addView(waVar, dve.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        asb.l(waVar, 21, brb.A5, wqbVar);
        waVar.setOnScrollListener(new y(this, (byte) 17));
        addView(frameLayout, dve.e(-1, 200, 51));
        waVar.g3.O(false);
        O();
        int i = this.b.G3;
        this.K = new te7(i, aec.h(i).e());
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        int i2;
        if (i == 0) {
            n22 n22Var = this.x;
            n22Var.setAlpha(f);
            if (f > 0.0f) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            n22Var.setVisibility(i2);
        }
    }

    @Override
    public final void C(int i, int i2) {
        this.U = i2;
        O();
    }

    @Override
    public final void H(g22 g22Var) {
        Q();
        this.K.b();
        wa waVar = this.w;
        waVar.f3.g1(0, 0);
        waVar.g3.O(false);
    }

    @Override
    public final void J() {
        this.w.A0(0);
    }

    @Override
    public final boolean K(final boolean z, final int i, final int i2, final long j, final boolean z2) {
        HashSet hashSet = this.J;
        if (hashSet.size() != 0 && this.O != null && !this.G) {
            this.G = true;
            final ArrayList arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((cq6) it.next()).e);
            }
            o22 o22Var = this.b;
            return jk.Y(o22Var.G3, o22Var.W0(), o22Var.S0() + arrayList.size(), new rfc() {
                @Override
                public final void a(Object obj) {
                    y22 y22Var = y22.this;
                    v22 v22Var = y22Var.O;
                    o22 o22Var2 = y22Var.b;
                    v22Var.g(arrayList, o22Var2.V0().getText(), z, i, i2, j, z2, ((Long) obj).longValue());
                    o22Var2.a(true);
                }
            }, 0L);
        }
        return false;
    }

    public final void O() {
        int i;
        o22 o22Var = this.b;
        if (o22Var.o3.Q() > hm.L(20.0f)) {
            i = hm.L(8.0f);
            o22Var.r0 = false;
        } else {
            if (!hm.O1()) {
                Point point = hm.q;
                if (point.x > point.y) {
                    i = (int) (this.U / 3.5f);
                    o22Var.r0 = true;
                }
            }
            i = (this.U / 5) << 1;
            o22Var.r0 = true;
        }
        int i2 = i + hm.m;
        this.w.setPadding(0, (int) (this.y.c(0.0f) + hm.L(56.0f) + i2), 0, this.e);
    }

    public final void P(ebc ebcVar, View view) {
        if (ebcVar != null) {
            int i = ebcVar.d;
            if (i == this.S) {
                this.K.b();
                return;
            } else if (i == this.Q) {
                Q();
                return;
            } else if (i == this.R) {
                R();
                return;
            }
        }
        if (!(view instanceof pha)) {
            return;
        }
        pha phaVar = (pha) view;
        cq6 cq6Var = (cq6) phaVar.getTag();
        o22 o22Var = this.b;
        o22Var.getClass();
        int i2 = 1;
        if (o22Var.B1) {
            this.G = true;
            ArrayList arrayList = new ArrayList();
            arrayList.add(cq6Var.e);
            this.O.g(arrayList, o22Var.V0().getText(), false, 0, 0, 0L, false, 0L);
        } else {
            HashSet hashSet = this.J;
            if (hashSet.contains(cq6Var)) {
                hashSet.remove(cq6Var);
                ebcVar.e = false;
                phaVar.e(false, true);
                i2 = 2;
            } else {
                if (this.F >= 0) {
                    int size = hashSet.size();
                    int i3 = this.F;
                    if (size >= i3) {
                        String a0 = nd6.a0(null, null, 2131747146, nd6.G(i3, "Files", new Object[0]));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.a, getContext());
                        String M0 = nd6.M0(2131689472, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M0;
                        ieVar.U = a0;
                        b10.u(null, 2131747526, alertDialog$Builder, null);
                        return;
                    }
                }
                ebcVar.e = true;
                hashSet.add(cq6Var);
                phaVar.e(true, true);
            }
        }
        o22Var.G1(i2);
    }

    public final void Q() {
        hm.r(this.b0);
        String str = this.E;
        int i = 3;
        if (str != null && str.length() > 0 && this.E.length() < 3) {
            if (this.a0) {
                this.a0 = false;
                S();
                return;
            }
            return;
        }
        boolean equals = TextUtils.equals(this.W, this.E);
        ArrayList arrayList = this.M;
        if (!equals) {
            arrayList.clear();
            this.c0 = 0;
            this.d0 = false;
        }
        if (!arrayList.isEmpty() && !this.d0) {
            if (this.a0) {
                this.a0 = false;
                S();
                return;
            }
            return;
        }
        int i2 = this.b.G3;
        ye7 t1 = ye7.t1(i2);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
        int i3 = this.V;
        if (i3 >= 0) {
            connectionsManager.cancelRequest(i3, true);
            this.V = -1;
        }
        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = new TLRPC.TL_messages_searchGlobal();
        tL_messages_searchGlobal.filter = new TLRPC.TL_inputMessagesFilterMusic();
        String str2 = this.E;
        this.W = str2;
        if (str2 == null) {
            str2 = "";
        }
        tL_messages_searchGlobal.q = str2;
        if (!arrayList.isEmpty()) {
            i = 15;
        }
        tL_messages_searchGlobal.limit = i;
        if (arrayList.size() > 0) {
            s67 s67Var = ((cq6) b10.g(1, arrayList)).e;
            tL_messages_searchGlobal.offset_id = s67Var.e1();
            tL_messages_searchGlobal.offset_rate = this.c0;
            tL_messages_searchGlobal.offset_peer = t1.k1(s67.B1(s67Var.k.peer_id));
        } else {
            tL_messages_searchGlobal.offset_rate = 0;
            tL_messages_searchGlobal.offset_id = 0;
            tL_messages_searchGlobal.offset_peer = new TLRPC.TL_inputPeerEmpty();
        }
        this.V = connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new lc((byte) 0), new r22(this, t1, i2, (byte) 1));
        S();
    }

    public final void R() {
        hm.r(this.g0);
        if (!TextUtils.isEmpty(this.E) && this.E.length() >= 3) {
            if (!TextUtils.equals(this.f0, this.E)) {
                this.N.clear();
                this.h0 = false;
            }
            int i = this.b.G3;
            ye7 t1 = ye7.t1(i);
            ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
            int i2 = this.e0;
            if (i2 >= 0) {
                connectionsManager.cancelRequest(i2, true);
                this.e0 = -1;
            }
            String str = t1.m4.Q.f;
            if (!TextUtils.isEmpty(str)) {
                TLRPC.User user = this.i0;
                if (user == null) {
                    TLObject d2 = t1.d2(str);
                    if (d2 instanceof TLRPC.User) {
                        user = (TLRPC.User) d2;
                    } else {
                        user = null;
                    }
                    this.i0 = user;
                }
                if (user == null) {
                    if (!this.j0 && !this.k0) {
                        this.j0 = true;
                        t1.b2().a(str, null, new ox1(this, t1, (byte) 5));
                        return;
                    }
                    return;
                }
                TLRPC.User f = aec.h(i).f();
                TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
                tL_messages_getInlineBotResults.bot = t1.r1(this.i0);
                tL_messages_getInlineBotResults.peer = ye7.o1(f);
                String str2 = "";
                tL_messages_getInlineBotResults.offset = (this.N.isEmpty() || (r4 = this.l0) == null) ? "" : "";
                String str3 = this.E;
                if (str3 != null) {
                    str2 = str3;
                }
                this.f0 = str2;
                tL_messages_getInlineBotResults.query = str2;
                this.e0 = connectionsManager.sendRequestTyped(tL_messages_getInlineBotResults, new lc((byte) 0), new r22(this, t1, i, (byte) 0));
                S();
            }
        } else if (this.n0) {
            this.n0 = false;
            S();
        }
    }

    public final void S() {
        p22 p22Var = this.T;
        hm.r(p22Var);
        hm.c3(p22Var);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.g2;
        int i4 = op7.h2;
        wa waVar = this.w;
        int i5 = op7.f2;
        if (i != i5 && i != i4 && i != i3) {
            if (i == op7.V3 && objArr[0] == this.K && waVar != null) {
                waVar.g3.O(true);
            }
        } else if (i != i5 && i != i3) {
            if (i == i4 && ((s67) objArr[0]).T == 0) {
                int childCount = waVar.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = waVar.getChildAt(i6);
                    if (childAt instanceof pha) {
                        pha phaVar = (pha) childAt;
                        if (phaVar.getMessage() != null) {
                            phaVar.g(false, true);
                        }
                    }
                }
            }
        } else {
            int childCount2 = waVar.getChildCount();
            for (int i7 = 0; i7 < childCount2; i7++) {
                View childAt2 = waVar.getChildAt(i7);
                if (childAt2 instanceof pha) {
                    pha phaVar2 = (pha) childAt2;
                    if (phaVar2.getMessage() != null) {
                        phaVar2.g(false, true);
                    }
                }
            }
        }
    }

    @Override
    public int getCurrentItemTop() {
        int i;
        wa waVar = this.w;
        if (waVar.getChildCount() > 0) {
            boolean z = false;
            int i2 = Integer.MAX_VALUE;
            for (int i3 = 0; i3 < waVar.getChildCount(); i3++) {
                View childAt = waVar.getChildAt(i3);
                int S = RecyclerView.S(childAt);
                if (S == 0) {
                    z = true;
                }
                if (S >= 0 && childAt.getTop() < i2) {
                    i2 = childAt.getTop();
                }
            }
            if (i2 != Integer.MAX_VALUE) {
                int L = (((i2 - hm.L(56.0f)) - ((int) this.y.c(0.0f))) - hm.m) - hm.L(8.0f);
                if (L > 0 && z) {
                    i = L;
                } else {
                    i = 0;
                }
                fn0 fn0Var = this.n;
                if (L >= 0 && z) {
                    fn0Var.a(false, true);
                } else {
                    fn0Var.a(true, true);
                    L = i;
                }
                this.r.setTranslationY(L);
                return hm.L(12.0f) + L;
            }
        }
        return Integer.MAX_VALUE;
    }

    @Override
    public int getFirstOffset() {
        return hm.L(4.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return (this.w.getPaddingTop() - hm.L(56.0f)) - ((int) this.y.c(0.0f));
    }

    public ArrayList<s67> getSelected() {
        ArrayList<s67> arrayList = new ArrayList<>();
        Iterator it = this.J.iterator();
        while (it.hasNext()) {
            arrayList.add(((cq6) it.next()).e);
        }
        return arrayList;
    }

    @Override
    public int getSelectedItemsCount() {
        return this.J.size();
    }

    @Override
    public ArrayList<csb> getThemeDescriptions() {
        ArrayList<csb> arrayList = new ArrayList<>();
        int i = brb.A5;
        wa waVar = this.w;
        arrayList.add(new csb(waVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(waVar, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.i6));
        arrayList.add(new csb(waVar, 0, new Class[]{View.class}, brb.j0, (Drawable[]) null, (bsb) null, brb.d7));
        arrayList.add(new csb(waVar, 8192, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.i7));
        arrayList.add(new csb(waVar, 16384, new Class[]{pha.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, brb.k7));
        arrayList.add(new csb(waVar, 4, new Class[]{pha.class}, brb.f3, (Drawable[]) null, (bsb) null, brb.G6));
        arrayList.add(new csb(waVar, 4, new Class[]{pha.class}, brb.g3, (Drawable[]) null, (bsb) null, brb.z6));
        return arrayList;
    }

    @Override
    public final void p() {
        u();
        o22 o22Var = this.b;
        op7.f(o22Var.G3).n(this, op7.f2);
        int i = o22Var.G3;
        op7.f(i).n(this, op7.h2);
        op7.f(i).n(this, op7.g2);
        op7.f(i).n(this, op7.V3);
    }

    @Override
    public final boolean q() {
        if (this.P != null && MediaController.z().H(this.P)) {
            MediaController.z().m(true, true, false, false);
        }
        return false;
    }

    public void setDelegate(v22 v22Var) {
        this.O = v22Var;
    }

    public void setMaxSelectedFiles(int i) {
        this.F = i;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    public void setupBlurredSearchField(lm0 lm0Var) {
        wqb wqbVar = this.a;
        k22 k22Var = this.s;
        if (k22Var != null) {
            k22Var.setupBlurredBackground(lm0Var.c(k22Var, swd.n(wqbVar), false));
        }
        el3 el3Var = this.y;
        if (el3Var != null) {
            jm0 c = lm0Var.c(el3Var, swd.n(wqbVar), false);
            c.s(hm.L(24.0f));
            c.r(hm.L(7.0f));
            el3Var.setBlurredBackground(c);
        }
    }

    @Override
    public final void t() {
        this.J.clear();
    }

    @Override
    public final void u() {
        if (this.P != null && MediaController.z().H(this.P)) {
            MediaController.z().m(true, true, false, false);
        }
        this.P = null;
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void X(float f, int i) {
    }
}
