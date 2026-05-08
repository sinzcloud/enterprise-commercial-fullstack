export function hasPerm(code: string) {
  const permissions = JSON.parse(localStorage.getItem('permissions') || '[]')
  return permissions.includes(code)
}
