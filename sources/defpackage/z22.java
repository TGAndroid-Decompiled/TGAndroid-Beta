package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class z22 implements nbf {
    public final byte a;
    public final g32 b;
    public final mk7 c;
    public final int d;

    public z22(g32 g32Var, mk7 mk7Var, int i, byte b) {
        this.a = b;
        this.b = g32Var;
        this.c = mk7Var;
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
        mk7 mk7Var = this.c;
        g32 g32Var = this.b;
        switch (b) {
            case 0:
                edd eddVar = (edd) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                g32Var.s0 = -1;
                g32Var.B0 = false;
                if (eddVar != null) {
                    mk7Var.o4(eddVar.users, false);
                    ArrayList<ntb> arrayList = eddVar.results;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        ntb ntbVar = arrayList.get(i2);
                        i2++;
                        ntb ntbVar2 = ntbVar;
                        if (ntbVar2 instanceof otb) {
                            otb otbVar = (otb) ntbVar2;
                            if (otbVar.document != null) {
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                int i3 = g32Var.A0;
                                g32Var.A0 = i3 - 1;
                                tL_message.id = i3;
                                tL_message.peer_id = new TLObject();
                                ?? tLObject = new TLObject();
                                tL_message.from_id = tLObject;
                                ukc ukcVar = tL_message.peer_id;
                                long e = t9f.h(i).e();
                                tLObject.user_id = e;
                                ukcVar.user_id = e;
                                tL_message.date = (int) (System.currentTimeMillis() / 1000);
                                tL_message.message = "";
                                TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                                tL_message.media = tL_messageMediaDocument;
                                tL_messageMediaDocument.flags |= 3;
                                tL_messageMediaDocument.document = otbVar.document;
                                tL_message.flags |= 768;
                                ?? obj3 = new Object();
                                dc7 dc7Var = new dc7(i, tL_message, false, true);
                                obj3.e = dc7Var;
                                TLRPC.Document I0 = dc7Var.I0();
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
                                        g32Var.e0.add(obj3);
                                    }
                                }
                            }
                        }
                    }
                    g32Var.z0 = eddVar.next_offset;
                    g32Var.v0 = !TextUtils.isEmpty(str);
                    g32Var.h0();
                    return;
                }
                return;
            default:
                ifd ifdVar = (ifd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList2 = g32Var.d0;
                g32Var.m0 = -1;
                g32Var.o0 = false;
                if (ifdVar != null) {
                    mk7Var.o4(ifdVar.users, false);
                    mk7Var.h4(ifdVar.chats, false);
                    ArrayList<TLRPC.Message> arrayList3 = ifdVar.messages;
                    int size2 = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        TLRPC.Message message = arrayList3.get(i5);
                        i5++;
                        ?? obj4 = new Object();
                        dc7 dc7Var2 = new dc7(i, message, false, true);
                        obj4.e = dc7Var2;
                        TLRPC.Document I02 = dc7Var2.I0();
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
                    int i7 = ifdVar.next_rate;
                    g32Var.q0 = i7;
                    if (i7 != 0 || (ifdVar.count > 0 && arrayList2.size() < ifdVar.count)) {
                        z = true;
                    }
                    g32Var.r0 = z;
                    g32Var.h0();
                    return;
                }
                return;
        }
    }
}
