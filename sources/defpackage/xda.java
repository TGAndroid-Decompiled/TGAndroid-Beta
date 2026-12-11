package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class xda implements Runnable {
    public final tca E;
    public final long F;
    public final long G;
    public final long H;
    public final pc7 I;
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
    public final ca7 f;
    public final boolean h;
    public final ca7 n;
    public final ca7 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final wv1 y;

    public xda(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, wv1 wv1Var, ca7 ca7Var, ca7 ca7Var2, ca7 ca7Var3, pc7 pc7Var, tca tcaVar, wmc wmcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = wmcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = ca7Var;
        this.h = z;
        this.n = ca7Var2;
        this.r = ca7Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = wv1Var;
        this.E = tcaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = pc7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xda.run():void");
    }

    public xda(ca7 ca7Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, hfa hfaVar, long j, ca7 ca7Var2, ca7 ca7Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, wv1 wv1Var, tca tcaVar, boolean z2, long j2, boolean z3, long j3, long j4, pc7 pc7Var, bq8 bq8Var) {
        this.f = ca7Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = hfaVar;
        this.c = j;
        this.n = ca7Var2;
        this.r = ca7Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = wv1Var;
        this.E = tcaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = pc7Var;
        this.O = bq8Var;
    }
}
