package org.telegram.utils.twidget;
public final class g implements n1g, m1g {
    public final Object a;

    public g(Object obj) {
        this.a = obj;
    }

    @Override
    public final void a(byte[] bArr) {
        WidgetEngineBackend.k((WidgetEngineBackend) this.a, bArr);
    }

    @Override
    public final void mo22run() {
        WidgetEngineBackend.m((n1g) this.a);
    }
}
