<template>
  <div class="bg-light min-vh-100">
    <nav class="navbar navbar-expand-lg bg-white border-bottom sticky-top">
      <div class="container">
        <a class="navbar-brand fw-semibold" href="#">Siemens Book</a>
        <div class="d-flex gap-2">
          <RouterLink class="btn btn-outline-secondary btn-sm" to="/">Home</RouterLink>
          <RouterLink class="btn btn-outline-secondary btn-sm" to="/authors">Authors</RouterLink>
          <RouterLink class="btn btn-outline-secondary btn-sm" to="/genres">Genres</RouterLink>
          <RouterLink class="btn btn-primary btn-sm" to="/books">Books</RouterLink>
        </div>
      </div>
    </nav>

    <main class="container py-4">
      <RouterView />
    </main>

    <footer class="container pb-4 text-center text-muted small">
      Built for the challenge • Vue 3 + Bootstrap 5
    </footer>
  </div>
</template>