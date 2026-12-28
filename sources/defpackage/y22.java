package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class y22 implements w7f {
    public final byte a;
    public final f32 b;
    public final gj7 c;
    public final int d;

    public y22(f32 f32Var, gj7 gj7Var, int i, byte b) {
        this.a = b;
        this.b = f32Var;
        this.c = gj7Var;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2;
        byte b = this.a;
        boolean z = false;
        int i = this.d;
        gj7 gj7Var = this.c;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                kad kadVar = (kad) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                f32Var.s0 = -1;
                f32Var.B0 = false;
                if (kadVar != null) {
                    gj7Var.q4(kadVar.users, false);
                    ArrayList<frb> arrayList = kadVar.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        frb frbVar = arrayList.get(i2);
                        i2++;
                        frb frbVar2 = frbVar;
                        if (frbVar2 instanceof grb) {
                            grb grbVar = (grb) frbVar2;
                            if (grbVar.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i3 = f32Var.A0;
                                f32Var.A0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                cic cicVar = tL_message.peer_id;
                                long e = b6f.h(i).e();
                                tLObject.user_id = e;
                                cicVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = grbVar.document;
                                tL_message.flags |= 768;
                                ?? obj3 = new Object();
                                xa7 xa7Var = new xa7(i, tL_message, false, true);
                                obj3.e = xa7Var;
                                TLRPC.Document I0 = xa7Var.I0();
                                if (I0 != null) {
                                    int i4 = 0;
                                    while (true) {
                                        if (i4 < I0.attributes.size()) {
                                            if (I0.attributes.get(i4) instanceof TLRPC.TL_documentAttributeAudio) {
                                                tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) I0.attributes.get(i4);
                                            } else {
                                                i4++;
                                            }
                                        } else {
                                            tL_documentAttributeAudio = null;
                                        }
                                    }
                                    if (tL_documentAttributeAudio != null) {
                                        obj3.a = tL_documentAttributeAudio.performer;
                                        obj3.b = tL_documentAttributeAudio.title;
                                        obj3.c = (int) tL_documentAttributeAudio.duration;
                                        f32Var.e0.add(obj3);
                                    }
                                }
                            }
                        }
                    }
                    f32Var.z0 = kadVar.next_offset;
                    f32Var.v0 = !TextUtils.isEmpty(str);
                    f32Var.h0();
                    return;
                }
                return;
            default:
                pcd pcdVar = (pcd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList2 = f32Var.d0;
                f32Var.m0 = -1;
                f32Var.o0 = false;
                if (pcdVar != null) {
                    gj7Var.q4(pcdVar.users, false);
                    gj7Var.j4(pcdVar.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = pcdVar.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        ?? obj4 = new Object();
                        xa7 xa7Var2 = new xa7(i, message, false, true);
                        obj4.e = xa7Var2;
                        TLRPC.Document I02 = xa7Var2.I0();
                        if (I02 != null) {
                            int i6 = 0;
                            while (true) {
                                if (i6 < I02.attributes.size()) {
                                    if (I02.attributes.get(i6) instanceof TLRPC.TL_documentAttributeAudio) {
                                        tL_documentAttributeAudio2 = (TLRPC.TL_documentAttributeAudio) I02.attributes.get(i6);
                                    } else {
                                        i6++;
                                    }
                                } else {
                                    tL_documentAttributeAudio2 = null;
                                }
                            }
                            if (tL_documentAttributeAudio2 != null) {
                                obj4.a = tL_documentAttributeAudio2.performer;
                                obj4.b = tL_documentAttributeAudio2.title;
                                obj4.c = (int) tL_documentAttributeAudio2.duration;
                                arrayList2.add(obj4);
                            }
                        }
                    }
                    int i7 = pcdVar.next_rate;
                    f32Var.q0 = i7;
                    if (i7 != 0 || (pcdVar.count > 0 && arrayList2.size() < pcdVar.count)) {
                        z = true;
                    }
                    f32Var.r0 = z;
                    f32Var.h0();
                    return;
                }
                return;
        }
    }
}
