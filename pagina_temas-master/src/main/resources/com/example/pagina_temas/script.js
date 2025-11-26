// Progressive enhancement + smooth scroll + reveal-on-scroll
// Make content visible by default; only animate when JS is available.
(function() {
  // Mark that JS is enabled to activate CSS animations progressively
  document.documentElement.classList.add('js');

  // Detect JavaFX WebView to apply lightweight CSS (avoid GPU texture issues)
  try {
    var ua = navigator.userAgent || '';
    if (ua.indexOf('JavaFX') !== -1) {
      document.documentElement.classList.add('fx-webview');
    }
  } catch (e) { /* ignore */ }

  // Add visible class when sections enter viewport (guard older WebKit)
  if ('IntersectionObserver' in window) {
    const observer = new IntersectionObserver((entries) => {
      entries.forEach(e => {
        if (e.isIntersecting) {
          e.target.classList.add('visible');
          observer.unobserve(e.target);
        }
      });
    }, { root: null, rootMargin: '0px 0px -10% 0px', threshold: 0.15 });

    document.querySelectorAll('.reveal').forEach(el => observer.observe(el));
  } else {
    // Fallback: show all immediately if IO is not supported
    document.querySelectorAll('.reveal').forEach(el => el.classList.add('visible'));
  }

  // Improve in-page anchor scrolling offset for fixed nav (mobile)
  const links = document.querySelectorAll('a[href^="#"]');
  links.forEach(link => {
    link.addEventListener('click', (e) => {
      const id = link.getAttribute('href');
      if (!id || id === '#') return;
      const target = document.querySelector(id);
      if (target) {
        e.preventDefault();
        const y = target.getBoundingClientRect().top + window.pageYOffset - 10;
        if ('scrollBehavior' in document.documentElement.style) {
          window.scrollTo({ top: y, behavior: 'smooth' });
        } else {
          window.scrollTo(0, y);
        }
      }
    });
  });
})();