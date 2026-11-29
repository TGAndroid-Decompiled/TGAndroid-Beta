package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class y8a implements Runnable {
    public final u7a E;
    public final long F;
    public final long G;
    public final long H;
    public final e97 I;
    public final boolean J;
    public final Object K;
    public final Object L;
    public final Object M;
    public final Object N;
    public final Object O;
    public final byte a = 1;
    public final String b;
    public final long c;
    public final int d;
    public final k5 e;
    public final s67 f;
    public final boolean h;
    public final s67 n;
    public final s67 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final ov1 y;

    public y8a(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, ov1 ov1Var, s67 s67Var, s67 s67Var2, s67 s67Var3, e97 e97Var, u7a u7aVar, qhc qhcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = qhcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = s67Var;
        this.h = z;
        this.n = s67Var2;
        this.r = s67Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = ov1Var;
        this.E = u7aVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = e97Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y8a.run():void");
    }

    public y8a(s67 s67Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, iaa iaaVar, long j, s67 s67Var2, s67 s67Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, ov1 ov1Var, u7a u7aVar, boolean z2, long j2, boolean z3, long j3, long j4, e97 e97Var, wk8 wk8Var) {
        this.f = s67Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = iaaVar;
        this.c = j;
        this.n = s67Var2;
        this.r = s67Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = ov1Var;
        this.E = u7aVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = e97Var;
        this.O = wk8Var;
    }
}
