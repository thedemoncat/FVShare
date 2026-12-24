package com.umeng.analytics.pro;

import com.umeng.analytics.pro.AbstractC1555co;
import com.umeng.analytics.pro.InterfaceC1552cl;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.umeng.analytics.pro.co */
/* JADX INFO: compiled from: TUnion.java */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC1555co<T extends AbstractC1555co<?, ?>, F extends InterfaceC1552cl> implements InterfaceC1545ce<T, F> {

    /* JADX INFO: renamed from: c */
    private static final Map<Class<? extends InterfaceC1579dl>, InterfaceC1580dm> f749c = new HashMap();

    /* JADX INFO: renamed from: a */
    protected Object f750a;

    /* JADX INFO: renamed from: b */
    protected F f751b;

    /* JADX INFO: renamed from: a */
    protected abstract F m899a(short s);

    /* JADX INFO: renamed from: a */
    protected abstract Object m902a(AbstractC1571dd abstractC1571dd, C1565cy c1565cy) throws C1551ck;

    /* JADX INFO: renamed from: a */
    protected abstract Object m903a(AbstractC1571dd abstractC1571dd, short s) throws C1551ck;

    /* JADX INFO: renamed from: b */
    protected abstract void m906b(F f, Object obj) throws ClassCastException;

    /* JADX INFO: renamed from: c */
    protected abstract C1565cy m908c(F f);

    /* JADX INFO: renamed from: c */
    protected abstract void m910c(AbstractC1571dd abstractC1571dd) throws C1551ck;

    /* JADX INFO: renamed from: d */
    protected abstract void m912d(AbstractC1571dd abstractC1571dd) throws C1551ck;

    /* JADX INFO: renamed from: e */
    protected abstract C1576di m914e();

    protected AbstractC1555co() {
        this.f751b = null;
        this.f750a = null;
    }

    static {
        f749c.put(AbstractC1581dn.class, new b(null));
        f749c.put(AbstractC1582do.class, new d(null));
    }

    protected AbstractC1555co(F f, Object obj) {
        m905a(f, obj);
    }

    protected AbstractC1555co(AbstractC1555co<T, F> abstractC1555co) {
        if (!abstractC1555co.getClass().equals(getClass())) {
            throw new ClassCastException();
        }
        this.f751b = abstractC1555co.f751b;
        this.f750a = m894a(abstractC1555co.f750a);
    }

    /* JADX INFO: renamed from: a */
    private static Object m894a(Object obj) {
        if (obj instanceof InterfaceC1545ce) {
            return ((InterfaceC1545ce) obj).mo409p();
        }
        if (obj instanceof ByteBuffer) {
            return C1546cf.m872d((ByteBuffer) obj);
        }
        if (obj instanceof List) {
            return m895a((List) obj);
        }
        if (obj instanceof Set) {
            return m897a((Set) obj);
        }
        if (obj instanceof Map) {
            return m896a((Map<Object, Object>) obj);
        }
        return obj;
    }

    /* JADX INFO: renamed from: a */
    private static Map m896a(Map<Object, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            map2.put(m894a(entry.getKey()), m894a(entry.getValue()));
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    private static Set m897a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(m894a(it.next()));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: a */
    private static List m895a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(m894a(it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public F m898a() {
        return this.f751b;
    }

    /* JADX INFO: renamed from: c */
    public Object m909c() {
        return this.f750a;
    }

    /* JADX INFO: renamed from: a */
    public Object m901a(F f) {
        if (f != this.f751b) {
            throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.f751b);
        }
        return m909c();
    }

    /* JADX INFO: renamed from: a */
    public Object m900a(int i) {
        return m901a(m899a((short) i));
    }

    /* JADX INFO: renamed from: d */
    public boolean m913d() {
        return this.f751b != null;
    }

    /* JADX INFO: renamed from: b */
    public boolean m907b(F f) {
        return this.f751b == f;
    }

    /* JADX INFO: renamed from: c */
    public boolean m911c(int i) {
        return m907b(m899a((short) i));
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a */
    public void mo386a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f749c.get(abstractC1571dd.mo1003D()).mo415b().mo413b(abstractC1571dd, this);
    }

    /* JADX INFO: renamed from: a */
    public void m905a(F f, Object obj) {
        m906b(f, obj);
        this.f751b = f;
        this.f750a = obj;
    }

    /* JADX INFO: renamed from: a */
    public void m904a(int i, Object obj) {
        m905a(m899a((short) i), obj);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo391b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f749c.get(abstractC1571dd.mo1003D()).mo415b().mo411a(abstractC1571dd, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(" ");
        if (m898a() != null) {
            Object objM909c = m909c();
            sb.append(m908c(m898a()).f814a);
            sb.append(":");
            if (objM909c instanceof ByteBuffer) {
                C1546cf.m867a((ByteBuffer) objM909c, sb);
            } else {
                sb.append(objM909c.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public final void mo390b() {
        this.f751b = null;
        this.f750a = null;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.co$b */
    /* JADX INFO: compiled from: TUnion.java */
    private static class b implements InterfaceC1580dm {
        private b() {
        }

        /* synthetic */ b(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1580dm
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo415b() {
            return new a(null);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.co$a */
    /* JADX INFO: compiled from: TUnion.java */
    private static class a extends AbstractC1581dn<AbstractC1555co> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, AbstractC1555co abstractC1555co) throws C1551ck {
            abstractC1555co.f751b = null;
            abstractC1555co.f750a = null;
            abstractC1571dd.mo956j();
            C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
            abstractC1555co.f750a = abstractC1555co.m902a(abstractC1571dd, c1565cyMo958l);
            if (abstractC1555co.f750a != null) {
                abstractC1555co.f751b = (F) abstractC1555co.m899a(c1565cyMo958l.f816c);
            }
            abstractC1571dd.mo959m();
            abstractC1571dd.mo958l();
            abstractC1571dd.mo957k();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, AbstractC1555co abstractC1555co) throws C1551ck {
            if (abstractC1555co.m898a() == null || abstractC1555co.m909c() == null) {
                throw new C1572de("Cannot write a TUnion with no set value!");
            }
            abstractC1571dd.mo940a(abstractC1555co.m914e());
            abstractC1571dd.mo935a(abstractC1555co.m908c(abstractC1555co.f751b));
            abstractC1555co.m910c(abstractC1571dd);
            abstractC1571dd.mo947c();
            abstractC1571dd.mo949d();
            abstractC1571dd.mo946b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.co$d */
    /* JADX INFO: compiled from: TUnion.java */
    private static class d implements InterfaceC1580dm {
        private d() {
        }

        /* synthetic */ d(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1580dm
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c mo415b() {
            return new c(null);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.co$c */
    /* JADX INFO: compiled from: TUnion.java */
    private static class c extends AbstractC1582do<AbstractC1555co> {
        private c() {
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, AbstractC1555co abstractC1555co) throws C1551ck {
            abstractC1555co.f751b = null;
            abstractC1555co.f750a = null;
            short sMo968v = abstractC1571dd.mo968v();
            abstractC1555co.f750a = abstractC1555co.m903a(abstractC1571dd, sMo968v);
            if (abstractC1555co.f750a != null) {
                abstractC1555co.f751b = (F) abstractC1555co.m899a(sMo968v);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, AbstractC1555co abstractC1555co) throws C1551ck {
            if (abstractC1555co.m898a() == null || abstractC1555co.m909c() == null) {
                throw new C1572de("Cannot write a TUnion with no set value!");
            }
            abstractC1571dd.mo943a(abstractC1555co.f751b.mo422a());
            abstractC1555co.m912d(abstractC1571dd);
        }
    }
}
