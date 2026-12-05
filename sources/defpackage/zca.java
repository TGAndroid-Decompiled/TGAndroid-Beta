package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class zca implements Runnable {
    public final vba E;
    public final long F;
    public final long G;
    public final long H;
    public final qb7 I;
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
    public final e97 f;
    public final boolean h;
    public final e97 n;
    public final e97 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final qv1 y;

    public zca(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, qv1 qv1Var, e97 e97Var, e97 e97Var2, e97 e97Var3, qb7 qb7Var, vba vbaVar, emc emcVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = emcVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = e97Var;
        this.h = z;
        this.n = e97Var2;
        this.r = e97Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = qv1Var;
        this.E = vbaVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = qb7Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zca.run():void");
    }

    public zca(e97 e97Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, jea jeaVar, long j, e97 e97Var2, e97 e97Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, qv1 qv1Var, vba vbaVar, boolean z2, long j2, boolean z3, long j3, long j4, qb7 qb7Var, yo8 yo8Var) {
        this.f = e97Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = jeaVar;
        this.c = j;
        this.n = e97Var2;
        this.r = e97Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = qv1Var;
        this.E = vbaVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = qb7Var;
        this.O = yo8Var;
    }
}
